package use_case.vote_prediction;

public class VotePredictionInteractor implements VotePredictionInputBoundary {
    private final VotePredictionDataAccessInterface data;
    private final VotePredictionOutputBoundary presenter;

    public VotePredictionInteractor(VotePredictionDataAccessInterface data, VotePredictionOutputBoundary presenter) {
        this.data = data;
        this.presenter = presenter;
    }

    @Override
    public void execute(VotePredictionInputData input) {
        VotePredictionOutputData output;
        try {
            if (input == null || input.getUserId() == null || input.getUserId().isBlank()) { throw new IllegalArgumentException("Please log in before voting"); }
            if (input.getQuantity() <= 0) { throw new IllegalArgumentException("Quantity must be positive"); }
            output = data.purchase(input);
        } catch (RuntimeException ex) {
            presenter.prepareFailView(ex.getMessage());
            return;
        }
        presenter.prepareSuccessView(output);
    }
}
