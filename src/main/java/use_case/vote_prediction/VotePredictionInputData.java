package use_case.vote_prediction;

/**
 * The Input Data for the Vote Prediction Use Case.
 */
public class VotePredictionInputData {

    private final int quantity;
    private final String title;
    private final String optionText;
    private final String userId;

    public VotePredictionInputData(String title, String optionText, String userId) {
        this(title, optionText, userId, 1);
    }

    public VotePredictionInputData(String title, String optionText, String userId, int quantity) {
        this.quantity = quantity;
        this.title = title;
        this.optionText = optionText;
        this.userId = userId;
    }

    public int getQuantity() { return quantity; }

    public String getTitle() {
        return title;
    }

    public String getOptionText() {
        return optionText;
    }

    public String getUserId() {
        return userId;
    }
}
