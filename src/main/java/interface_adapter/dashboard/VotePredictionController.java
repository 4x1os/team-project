package interface_adapter.dashboard;

import java.util.function.Supplier;

import use_case.vote_prediction.VotePredictionInputBoundary;
import use_case.vote_prediction.VotePredictionInputData;

public class VotePredictionController {
    private final VotePredictionInputBoundary interactor;
    private final Supplier<String> currentUser;

    public VotePredictionController(VotePredictionInputBoundary interactor, Supplier<String> currentUser) {
        this.interactor = interactor;
        this.currentUser = currentUser;
    }

    public void execute(String title, String option, int quantity) {
        interactor.execute(new VotePredictionInputData(title, option, currentUser.get(), quantity));
    }
}
