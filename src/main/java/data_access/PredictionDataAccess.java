package data_access;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;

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
 * DAO for user data implemented using a File to persist the data.
 */
public class PredictionDataAccess implements CreatePredictionDataAccessInterface, FetchPredictionsDataAccessInterface, DeletePredictionDataAccessInterface, VotePredictionDataAccessInterface {
    private static final String PREDICTIONS = "predictions";

    private final Firestore database;

    public PredictionDataAccess(Firestore database) { this.database = database; }

    @Override 
    public boolean existsByTitle(String title) {
        if (title == null || title.isBlank()){ throw new IllegalArgumentException("Title cannot be empty");}
        DocumentReference docRef = database.collection("predictions").document(title);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        try{
            DocumentSnapshot document = future.get();
            return document.exists();
        } catch (Exception e){
            throw new RuntimeException("Database request failed: ", e);
        }
    }
    
    @Override 
    public void save(Prediction prediction){
        if (!isValidDocId(prediction.getTitle())) {
            throw new IllegalArgumentException("Prediction title contains characters not allowed in storage.");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("title", prediction.getTitle());
        data.put("description", prediction.getDescription());
        PredictionOption option1 = prediction.getOptions().get(0);
        PredictionOption option2 = prediction.getOptions().get(1);
        data.put("option1title",option1.getText());
        data.put("option2title",option2.getText());
        data.put("option1users",new ArrayList<>(option1.getVoterIds()));
        data.put("option2users",new ArrayList<>(option2.getVoterIds()));
        data.put("option1votes", option1.getVotes());
        data.put("option2votes", option2.getVotes());
        data.put("author", prediction.getAuthor());
        try {
            database.collection(PREDICTIONS).document(prediction.getTitle()).create(data).get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Could not save prediction", e);
        }
    }

    @Override 
    public List<Prediction> fetch(){
        List<Prediction> result = new ArrayList<>();

        try {
            QuerySnapshot collection = database.collection(PREDICTIONS).get().get();

            List<QueryDocumentSnapshot> documents = collection.getDocuments();

            for (QueryDocumentSnapshot doc : documents){
                result.add(readPrediction(doc.getData()));

            }

        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Firestore lookup failed", e);
        }


        return result;
    }

    @Override 
    public boolean delete(String prediction){
        try {
            database.collection("predictions").document(prediction).delete().get();
        } catch (Exception e){
            throw new RuntimeException("Error deleting prediction: ", e);
        }
        if (existsByTitle(prediction)){
            return false;
        } else {
            return true;
        }


    }


    static Prediction readPrediction(Map<String, Object> data) {
        List<PredictionOption> options = new ArrayList<>();
        for (int i = 1; i <= 2; i++) {
            PredictionOption option = new PredictionOption((String) data.get("option" + i + "title"));
            Object votes = data.get("option" + i + "votes");
            if (votes instanceof Map<?, ?>) {
                for (Map.Entry<?, ?> entry : ((Map<?, ?>) votes).entrySet()) {
                    if (!(entry.getKey() instanceof String) || !(entry.getValue() instanceof Number)) { throw new IllegalArgumentException("Invalid stored votes"); }
                    Number value = (Number) entry.getValue();
                    int quantity = Math.toIntExact(value.longValue());
                    if (value.doubleValue() != quantity) { throw new IllegalArgumentException("Invalid stored vote quantity"); }
                    option.addVotes((String) entry.getKey(), quantity);
                }
            } else if (votes != null) { throw new IllegalArgumentException("Invalid stored votes"); }
            else if (data.get("option" + i + "users") instanceof List<?>) {
                for (Object user : (List<?>) data.get("option" + i + "users")) { option.addVote((String) user); }
            } else if (data.get("option" + i + "users") != null && !Boolean.FALSE.equals(data.get("option" + i + "users"))) {
                throw new IllegalArgumentException("Stored votes are missing their owners");
            }
            options.add(option);
        }
        return new Prediction((String) data.get("title"), (String) data.get("description"), options, (String) data.get("author"));
    }

    @Override
    public VotePredictionOutputData purchase(VotePredictionInputData input) {
        if (!isValidDocId(input.getTitle()) || !isValidDocId(input.getUserId())) { throw new IllegalArgumentException("Invalid prediction or user"); }
        DocumentReference predictionRef = database.collection(PREDICTIONS).document(input.getTitle());
        DocumentReference userRef = database.collection("users").document(input.getUserId());
        try {
            return database.runTransaction(transaction -> {
                DocumentSnapshot predictionDoc = transaction.get(predictionRef).get();
                DocumentSnapshot userDoc = transaction.get(userRef).get();
                if (!predictionDoc.exists() || !userDoc.exists()) { throw new IllegalArgumentException("Prediction or account does not exist"); }
                Object status = predictionDoc.get("status");
                if (Boolean.TRUE.equals(predictionDoc.get("resolved")) || (status != null && !"OPEN".equals(status))) { throw new IllegalArgumentException("Prediction is closed"); }
                Prediction prediction = readPrediction(predictionDoc.getData());
                User user = new User(input.getUserId(), "unused", "unused", false);
                Long balance = userDoc.getLong("tBucks");
                if (balance == null) { throw new IllegalArgumentException("Account balance is missing"); }
                user.setTBucks(Math.toIntExact(balance));
                prediction.purchaseVotes(user, input.getOptionText(), input.getQuantity());
                Map<String, Object> changes = new HashMap<>();
                Map<String, Integer> totals = new java.util.LinkedHashMap<>();
                for (int i = 0; i < prediction.getOptions().size(); i++) {
                    PredictionOption option = prediction.getOptions().get(i);
                    changes.put("option" + (i + 1) + "votes", option.getVotes());
                    changes.put("option" + (i + 1) + "users", new ArrayList<>(option.getVoterIds()));
                    totals.put(option.getText(), option.getVoteCount());
                }
                transaction.update(predictionRef, changes);
                transaction.update(userRef, "tBucks", user.getTBucks());
                return new VotePredictionOutputData(prediction.getTitle(), prediction.getDescription(), totals, user.getTBucks());
            }).get();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Voting interrupted; refresh before retrying", ex);
        } catch (ExecutionException ex) {
            for (Throwable cause = ex.getCause(); cause != null; cause = cause.getCause()) {
                if (cause instanceof IllegalArgumentException) { throw (IllegalArgumentException) cause; }
                if (cause instanceof ArithmeticException) { throw (ArithmeticException) cause; }
            }
            throw new IllegalStateException("Could not save vote; refresh before retrying", ex);
        }
    }

    private static boolean isValidDocId(String id) {
        return id != null && !id.isEmpty() && !id.contains("/") && !id.equals(".") && !id.equals("..");
    }
}
