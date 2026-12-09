package use_case.predictions;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import entity.Prediction;
import entity.PredictionOption;
import entity.User;
import entity.Vote;
import interface_adapter.dashboard.VotePredictionController;
import use_case.vote_prediction.VotePredictionDataAccessInterface;
import use_case.vote_prediction.VotePredictionInputData;
import use_case.vote_prediction.VotePredictionInteractor;
import use_case.vote_prediction.VotePredictionOutputBoundary;
import use_case.vote_prediction.VotePredictionOutputData;

class VotePredictionInteractorTest {
    private Prediction prediction() {
        return new Prediction("Question", "Description", Arrays.asList(new PredictionOption("Yes"), new PredictionOption("No")), "author");
    }

    @Test void purchasesAccumulateAndKeepTheUsersVoteRecords() {
        Prediction prediction = prediction();
        User user = new User("alice", "password", "email", true);
        prediction.purchaseVotes(user, "Yes", 3);
        Vote vote = prediction.purchaseVotes(user, "Yes", 2);
        assertEquals(495, user.getTBucks());
        assertEquals(5, prediction.getOptions().get(0).getQuantity("alice"));
        assertEquals(2, user.getVotes().size());
        assertEquals("Question", vote.getPredictionTitle());
        assertEquals("Yes", vote.getOptionText());
        assertEquals(2, vote.getValue());
        assertEquals("author", prediction.getAuthor());
        assertTrue(user.isAdmin());
    }

    @Test void invalidPurchasesLeaveBalanceAndVotesUnchanged() {
        Prediction prediction = prediction();
        User user = new User("alice", "password", "email");
        prediction.purchaseVotes(user, "Yes", 1);
        assertThrows(IllegalArgumentException.class, () -> prediction.purchaseVotes(user, "No", 1));
        assertThrows(IllegalArgumentException.class, () -> prediction.purchaseVotes(user, "Yes", 500));
        assertThrows(IllegalArgumentException.class, () -> prediction.purchaseVotes(user, "Yes", 0));
        assertThrows(IllegalArgumentException.class, () -> prediction.purchaseVotes(user, "Yes", -1));
        assertThrows(IllegalArgumentException.class, () -> prediction.purchaseVotes(user, "Missing", 1));
        assertEquals(499, user.getTBucks());
        assertEquals(1, prediction.getOptions().get(0).getVoteCount());
        assertEquals(1, user.getVotes().size());
    }

    @Test void countOverflowCannotSpendMoney() {
        Prediction prediction = prediction();
        prediction.getOptions().get(0).addVotes("bob", Integer.MAX_VALUE);
        User user = new User("alice", "password", "email");
        assertThrows(ArithmeticException.class, () -> prediction.purchaseVotes(user, "Yes", 1));
        assertEquals(500, user.getTBucks());
        assertTrue(user.getVotes().isEmpty());
    }

    @Test void controllerUsesTheSessionAndErrorsNeverPresentSuccess() {
        Prediction prediction = prediction();
        User user = new User("alice", "password", "email");
        Recorder presenter = new Recorder();
        VotePredictionDataAccessInterface data = input -> {
            prediction.purchaseVotes(user, input.getOptionText(), input.getQuantity());
            return new VotePredictionOutputData("Question", "Description", Collections.singletonMap("Yes", 2), user.getTBucks());
        };
        AtomicReference<String> session = new AtomicReference<>();
        VotePredictionController controller = new VotePredictionController(new VotePredictionInteractor(data, presenter), session::get);
        controller.execute("Question", "Yes", 2);
        assertNotNull(presenter.error);
        assertNull(presenter.output);
        session.set("alice");
        controller.execute("Question", "Yes", 2);
        assertEquals(498, presenter.output.getBalance());
        new VotePredictionInteractor(input -> { throw new IllegalStateException("Storage unavailable"); }, presenter)
                .execute(new VotePredictionInputData("Question", "Yes", "alice", 1));
        assertEquals("Storage unavailable", presenter.error);
        assertNull(presenter.output);
    }

    private static class Recorder implements VotePredictionOutputBoundary {
        String error;
        VotePredictionOutputData output;
        public void prepareSuccessView(VotePredictionOutputData output) { this.output = output; error = null; }
        public void prepareFailView(String error) { this.error = error; output = null; }
    }
}
