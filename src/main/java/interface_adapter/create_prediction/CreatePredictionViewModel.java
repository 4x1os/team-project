package interface_adapter.create_prediction;

public class CreatePredictionViewModel {

    private CreatePredictionState state = new CreatePredictionState();

    public static final String VIEW_NAME = "create prediction";

    public CreatePredictionState getState() { return this.state; }

    public void setState(CreatePredictionState state){ this.state = state; }


}
