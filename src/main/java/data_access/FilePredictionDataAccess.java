package data_access;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import entity.Prediction;
import entity.PredictionOption;
import entity.User;
import use_case.create_prediction.CreatePredictionDataAccessInterface;
import use_case.delete_prediction.DeletePredictionDataAccessInterface;
import use_case.fetch_predictions.FetchPredictionsDataAccessInterface;
import use_case.vote_prediction.VotePredictionDataAccessInterface;
import use_case.vote_prediction.VotePredictionInputData;
import use_case.vote_prediction.VotePredictionOutputData;

/**
 * DAO for prediction data implemented using CSV files to persist the data. Should only be used
 * in testing only.
 */
public class FilePredictionDataAccess implements CreatePredictionDataAccessInterface,
        FetchPredictionsDataAccessInterface, DeletePredictionDataAccessInterface,
        VotePredictionDataAccessInterface {

    private static final String PREDICTIONS_HEADER =
            "title,description,author,option1title,option2title,option1votes,option2votes";
    private static final String BALANCES_HEADER = "username,tBucks";

    /** Balance of a voter that has no row yet; matches the default tBucks of a user. */
    private static final int DEFAULT_BALANCE = 500;

    private final File predictionsFile;
    private final File balancesFile;

    // Maps a prediction title to its Prediction, in insertion order
    private final Map<String, Prediction> predictions = new LinkedHashMap<>();

    // Maps a username to the tBucks balance
    private final Map<String, Integer> balances = new LinkedHashMap<>();

    /**
     * Creates the DAO, loading the given files. Files that do not exist yet are created with only a header.
     * @param predictionsCsvPath path of the CSV file holding the predictions
     * @param balancesCsvPath path of the CSV file holding the voters' tBucks balances
     */
    public FilePredictionDataAccess(String predictionsCsvPath, String balancesCsvPath) {
        predictionsFile = new File(predictionsCsvPath);
        balancesFile = new File(balancesCsvPath);

        if (!predictionsFile.exists()) {
            writePredictions();
        }
        if (!balancesFile.exists()) {
            writeBalances();
        }

        for (List<String> row : readRows(predictionsFile, PREDICTIONS_HEADER)) {
            final Prediction prediction = toPrediction(row);
            if (predictions.put(prediction.getTitle(), prediction) != null) {
                throw new IllegalArgumentException("Duplicate prediction title: " + prediction.getTitle());
            }
        }
        for (List<String> row : readRows(balancesFile, BALANCES_HEADER)) {
            final int balance;
            try {
                balance = Integer.parseInt(row.get(1));
            }
            catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Invalid stored balance for " + row.get(0), ex);
            }
            if (balance < 0) {
                throw new IllegalArgumentException("Invalid stored balance for " + row.get(0));
            }
            balances.put(row.get(0), balance);
        }
    }

    @Override
    public synchronized boolean existsByTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        return predictions.containsKey(title);
    }

    @Override
    public synchronized void save(Prediction prediction) {
        if (prediction.getOptions().size() != 2) {
            throw new IllegalArgumentException("Predictions must have exactly 2 options to be stored.");
        }
        for (PredictionOption option : prediction.getOptions()) {
            for (String voter : option.getVoterIds()) {
                requireStorableUserId(voter);
            }
        }
        if (predictions.containsKey(prediction.getTitle())) {
            throw new IllegalArgumentException("Prediction already exists.");
        }
        predictions.put(prediction.getTitle(), prediction);
        try {
            writePredictions();
        }
        catch (UncheckedIOException ex) {
            predictions.remove(prediction.getTitle());
            throw new RuntimeException("Could not save prediction", ex);
        }
    }

    @Override
    public synchronized List<Prediction> fetch() {
        return new ArrayList<>(predictions.values());
    }

    @Override
    public synchronized boolean delete(String title) {
        final Prediction removed = predictions.remove(title);
        if (removed == null) {
            return true;
        }
        try {
            writePredictions();
        }
        catch (UncheckedIOException ex) {
            predictions.put(title, removed);
            throw new RuntimeException("Error deleting prediction: ", ex);
        }
        return !predictions.containsKey(title);
    }

    @Override
    public synchronized VotePredictionOutputData purchase(VotePredictionInputData input) {
        requireStorableUserId(input.getUserId());
        final Prediction existing = predictions.get(input.getTitle());
        if (existing == null) {
            throw new IllegalArgumentException("Prediction or account does not exist");
        }

    
        final Prediction prediction = copyOf(existing);
        final User user = new User(input.getUserId(), "unused", "unused", false);
        user.setTBucks(balances.getOrDefault(input.getUserId(), DEFAULT_BALANCE));
        prediction.purchaseVotes(user, input.getOptionText(), input.getQuantity());

        final Integer previousBalance = balances.get(input.getUserId());
        predictions.put(prediction.getTitle(), prediction);
        balances.put(input.getUserId(), user.getTBucks());
        try {
            writePredictions();
            writeBalances();
        }
        catch (UncheckedIOException ex) {
            predictions.put(existing.getTitle(), existing);
            if (previousBalance == null) {
                balances.remove(input.getUserId());
            }
            else {
                balances.put(input.getUserId(), previousBalance);
            }
            try {
                writePredictions();
            }
            catch (UncheckedIOException ignored) {
                throw new RuntimeException("Ignored result:", ignored);
            }
            throw new IllegalStateException("Could not save vote; refresh before retrying", ex);
        }

        final Map<String, Integer> totals = new LinkedHashMap<>();
        for (PredictionOption option : prediction.getOptions()) {
            totals.put(option.getText(), option.getVoteCount());
        }
        return new VotePredictionOutputData(prediction.getTitle(), prediction.getDescription(), totals,
                user.getTBucks());
    }

    private static void requireStorableUserId(String userId) {
        if (userId == null || userId.isBlank() || userId.contains(":") || userId.contains("|")) {
            throw new IllegalArgumentException("Invalid prediction or user");
        }
    }

    private static Prediction copyOf(Prediction prediction) {
        final List<PredictionOption> options = new ArrayList<>();
        for (PredictionOption original : prediction.getOptions()) {
            final PredictionOption option = new PredictionOption(original.getText());
            for (Map.Entry<String, Integer> vote : original.getVotes().entrySet()) {
                option.addVotes(vote.getKey(), vote.getValue());
            }
            options.add(option);
        }
        return new Prediction(prediction.getTitle(), prediction.getDescription(), options, prediction.getAuthor());
    }

    /**
     * Converts a CSV row into a Prediction by reusing the validation of
     * {@link PredictionDataAccess#readPrediction(Map)}.
     */
    private static Prediction toPrediction(List<String> row) {
        final Map<String, Object> data = new HashMap<>();
        data.put("title", row.get(0));
        data.put("description", row.get(1));
        data.put("author", row.get(2).isEmpty() ? null : row.get(2));
        data.put("option1title", row.get(3));
        data.put("option2title", row.get(4));
        data.put("option1votes", decodeVotes(row.get(5)));
        data.put("option2votes", decodeVotes(row.get(6)));
        return PredictionDataAccess.readPrediction(data);
    }

    private static Map<String, Integer> decodeVotes(String cell) {
        final Map<String, Integer> votes = new LinkedHashMap<>();
        if (cell.isEmpty()) {
            return votes;
        }
        for (String entry : cell.split("\\|", -1)) {
            final int separator = entry.lastIndexOf(':');
            if (separator <= 0) {
                throw new IllegalArgumentException("Invalid stored votes");
            }
            final int quantity;
            try {
                quantity = Integer.parseInt(entry.substring(separator + 1));
            }
            catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Invalid stored vote quantity", ex);
            }
            if (quantity <= 0 || votes.put(entry.substring(0, separator), quantity) != null) {
                throw new IllegalArgumentException("Invalid stored vote quantity");
            }
        }
        return votes;
    }

    private static String encodeVotes(PredictionOption option) {
        final List<String> entries = new ArrayList<>();
        for (Map.Entry<String, Integer> vote : option.getVotes().entrySet()) {
            entries.add(vote.getKey() + ":" + vote.getValue());
        }
        return String.join("|", entries);
    }

    private void writePredictions() {
        final StringBuilder content = new StringBuilder(PREDICTIONS_HEADER).append('\n');
        for (Prediction prediction : predictions.values()) {
            final PredictionOption option1 = prediction.getOptions().get(0);
            final PredictionOption option2 = prediction.getOptions().get(1);
            appendRow(content,
                    prediction.getTitle(),
                    prediction.getDescription(),
                    prediction.getAuthor(),
                    option1.getText(),
                    option2.getText(),
                    encodeVotes(option1),
                    encodeVotes(option2));
        }
        writeFile(predictionsFile, content.toString());
    }

    private void writeBalances() {
        final StringBuilder content = new StringBuilder(BALANCES_HEADER).append('\n');
        for (Map.Entry<String, Integer> balance : balances.entrySet()) {
            appendRow(content, balance.getKey(), String.valueOf(balance.getValue()));
        }
        writeFile(balancesFile, content.toString());
    }

    private static void appendRow(StringBuilder content, String... fields) {
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                content.append(',');
            }
            content.append(escape(fields[i]));
        }
        content.append('\n');
    }

    private static void writeFile(File file, String content) {
        try {
            final File parent = file.getAbsoluteFile().getParentFile();
            if (parent != null) {
                Files.createDirectories(parent.toPath());
            }
            Files.writeString(file.toPath(), content, StandardCharsets.UTF_8);
        }
        catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }

    /**
     * Reads the data rows (everything but the header) of a CSV file, checking that each has as many
     * columns as the header.
     */
    private static List<List<String>> readRows(File file, String expectedHeader) {
        final String content;
        try {
            content = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        }
        catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
        final List<List<String>> records = parseCsv(content);
        if (records.isEmpty()) {
            return records;
        }
        final List<String> header = records.remove(0);
        if (!String.join(",", header).equals(expectedHeader)) {
            throw new IllegalArgumentException("Unexpected CSV header in " + file.getName());
        }
        for (List<String> row : records) {
            if (row.size() != header.size()) {
                throw new IllegalArgumentException("Malformed CSV row in " + file.getName());
            }
        }
        return records;
    }

    /** Quotes a field if needed so that commas, quotes and line breaks survive a round trip. */
    private static String escape(String field) {
        if (field == null) {
            return "";
        }
        if (field.contains(",") || field.contains("\"") || field.contains("\n") || field.contains("\r")) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }

    /** Parses CSV text (RFC 4180 style quoting, including line breaks inside quoted fields). 
     * Parser was made with AI assistance 
    */
    private static List<List<String>> parseCsv(String content) {
        final List<List<String>> records = new ArrayList<>();
        List<String> row = new ArrayList<>();
        final StringBuilder field = new StringBuilder();
        boolean quoted = false;
        boolean started = false;

        for (int i = 0; i < content.length(); i++) {
            final char c = content.charAt(i);
            if (quoted) {
                if (c == '"') {
                    if (i + 1 < content.length() && content.charAt(i + 1) == '"') {
                        field.append('"');
                        i++;
                    }
                    else {
                        quoted = false;
                    }
                }
                else {
                    field.append(c);
                }
            }
            else if (c == '"') {
                quoted = true;
                started = true;
            }
            else if (c == ',') {
                row.add(field.toString());
                field.setLength(0);
                started = true;
            }
            else if (c == '\n' || c == '\r') {
                if (c == '\r' && i + 1 < content.length() && content.charAt(i + 1) == '\n') {
                    i++;
                }
                if (started) {
                    row.add(field.toString());
                    records.add(row);
                }
                row = new ArrayList<>();
                field.setLength(0);
                started = false;
            }
            else {
                field.append(c);
                started = true;
            }
        }
        if (quoted) {
            throw new IllegalArgumentException("Unterminated quoted field in CSV");
        }
        if (started) {
            row.add(field.toString());
            records.add(row);
        }
        return records;
    }
}
