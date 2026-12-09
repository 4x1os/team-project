package data_access;

import entity.Prediction;
import entity.PredictionOption;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import use_case.vote_prediction.VotePredictionInputData;
import use_case.vote_prediction.VotePredictionOutputData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FilePredictionDataAccessTest {
    @TempDir
    Path dir;

    private Path predictionsCsv;
    private Path balancesCsv;

    @BeforeEach
    void setUp() {
        predictionsCsv = dir.resolve("predictions.csv");
        balancesCsv = dir.resolve("balances.csv");
    }

    private FilePredictionDataAccess open() {
        return new FilePredictionDataAccess(predictionsCsv.toString(), balancesCsv.toString());
    }

    private Prediction prediction(String title, String description) {
        return new Prediction(title, description,
                Arrays.asList(new PredictionOption("Yes"), new PredictionOption("No")), "author");
    }

    @Test
    void savedPredictionsSurviveReloadingTheFiles() {
        FilePredictionDataAccess dao = open();
        Prediction prediction = prediction("Question", "Description");
        prediction.getOptions().get(0).addVotes("alice", 3);
        prediction.getOptions().get(1).addVotes("bob", 2);
        dao.save(prediction);

        List<Prediction> loaded = open().fetch();
        assertEquals(1, loaded.size());
        Prediction result = loaded.get(0);
        assertEquals("Question", result.getTitle());
        assertEquals("Description", result.getDescription());
        assertEquals("author", result.getAuthor());
        assertEquals("Yes", result.getOptions().get(0).getText());
        assertEquals("No", result.getOptions().get(1).getText());
        assertEquals(3, result.getOptions().get(0).getQuantity("alice"));
        assertEquals(2, result.getOptions().get(1).getQuantity("bob"));
    }

    @Test
    void commasQuotesAndNewlinesRoundTrip() {
        String title = "Will \"A\", \"B\" win?";
        String description = "Line one,\nline two with \"quotes\"\r\nand a third";
        open().save(prediction(title, description));

        Prediction result = open().fetch().get(0);
        assertEquals(title, result.getTitle());
        assertEquals(description, result.getDescription());
    }

    @Test
    void nullAuthorStaysNull() {
        open().save(new Prediction("Q", "D",
                Arrays.asList(new PredictionOption("Yes"), new PredictionOption("No")), null));
        assertNull(open().fetch().get(0).getAuthor());
    }

    @Test
    void existsByTitleAndDuplicateHandling() {
        FilePredictionDataAccess dao = open();
        assertFalse(dao.existsByTitle("Question"));
        dao.save(prediction("Question", "Description"));
        assertTrue(dao.existsByTitle("Question"));
        assertThrows(IllegalArgumentException.class, () -> dao.save(prediction("Question", "Other")));
        assertThrows(IllegalArgumentException.class, () -> dao.existsByTitle(" "));
        assertThrows(IllegalArgumentException.class, () -> dao.existsByTitle(null));
        assertEquals(1, open().fetch().size());
    }

    @Test
    void onlyTwoOptionPredictionsCanBeStored() {
        Prediction three = new Prediction("Q", "D", Arrays.asList(
                new PredictionOption("A"), new PredictionOption("B"), new PredictionOption("C")), "author");
        assertThrows(IllegalArgumentException.class, () -> open().save(three));
    }

    @Test
    void fetchKeepsInsertionOrder() {
        FilePredictionDataAccess dao = open();
        dao.save(prediction("First", "d"));
        dao.save(prediction("Second", "d"));
        dao.save(prediction("Third", "d"));
        List<Prediction> loaded = open().fetch();
        assertEquals("First", loaded.get(0).getTitle());
        assertEquals("Second", loaded.get(1).getTitle());
        assertEquals("Third", loaded.get(2).getTitle());
    }

    @Test
    void deleteRemovesThePredictionFromTheFile() {
        FilePredictionDataAccess dao = open();
        dao.save(prediction("Keep", "d"));
        dao.save(prediction("Remove", "d"));
        assertTrue(dao.delete("Remove"));
        assertFalse(dao.existsByTitle("Remove"));
        FilePredictionDataAccess reloaded = open();
        assertTrue(reloaded.existsByTitle("Keep"));
        assertFalse(reloaded.existsByTitle("Remove"));
    }

    @Test
    void purchasesDeductAndPersistBalancesAndVotes() {
        FilePredictionDataAccess dao = open();
        dao.save(prediction("Question", "Description"));

        VotePredictionOutputData first = dao.purchase(new VotePredictionInputData("Question", "Yes", "alice", 3));
        assertEquals(497, first.getBalance());
        assertEquals(3, first.getVotesByOption().get("Yes"));
        assertEquals(0, first.getVotesByOption().get("No"));

        VotePredictionOutputData second = open().purchase(new VotePredictionInputData("Question", "Yes", "alice", 2));
        assertEquals(495, second.getBalance());
        assertEquals(5, second.getVotesByOption().get("Yes"));

        Prediction stored = open().fetch().get(0);
        assertEquals(5, stored.getOptions().get(0).getQuantity("alice"));
    }

    @Test
    void invalidPurchasesLeaveBothFilesUnchanged() throws IOException {
        FilePredictionDataAccess dao = open();
        dao.save(prediction("Question", "Description"));
        dao.purchase(new VotePredictionInputData("Question", "Yes", "alice", 1));
        String predictionsBefore = Files.readString(predictionsCsv);
        String balancesBefore = Files.readString(balancesCsv);

        assertThrows(IllegalArgumentException.class,
                () -> dao.purchase(new VotePredictionInputData("Question", "No", "alice", 1)));
        assertThrows(IllegalArgumentException.class,
                () -> dao.purchase(new VotePredictionInputData("Question", "Yes", "alice", 500)));
        assertThrows(IllegalArgumentException.class,
                () -> dao.purchase(new VotePredictionInputData("Question", "Missing", "alice", 1)));
        assertThrows(IllegalArgumentException.class,
                () -> dao.purchase(new VotePredictionInputData("Nothing", "Yes", "alice", 1)));
        assertThrows(IllegalArgumentException.class,
                () -> dao.purchase(new VotePredictionInputData("Question", "Yes", "a:b", 1)));

        assertEquals(predictionsBefore, Files.readString(predictionsCsv));
        assertEquals(balancesBefore, Files.readString(balancesCsv));
        assertEquals(1, dao.fetch().get(0).getOptions().get(0).getVoteCount());
    }

    @Test
    void corruptFilesAreRejectedRatherThanReset() throws IOException {
        Files.writeString(predictionsCsv,
                "title,description,author,option1title,option2title,option1votes,option2votes\n"
                        + "Q,D,a,Yes,No,alice:0,\n");
        assertThrows(IllegalArgumentException.class, this::open);

        Files.writeString(predictionsCsv, "wrong,header\n");
        assertThrows(IllegalArgumentException.class, this::open);

        Files.writeString(predictionsCsv,
                "title,description,author,option1title,option2title,option1votes,option2votes\n");
        Files.writeString(balancesCsv, "username,tBucks\nalice,-5\n");
        assertThrows(IllegalArgumentException.class, this::open);
    }
}
