package use_case.predictions;
import use_case.create_prediction.CreatePredictionOutputBoundary;
import use_case.create_prediction.CreatePredictionOutputData;

public class CreatePredictionTestPresenter implements CreatePredictionOutputBoundary {
    
    private boolean succeeded;
    private boolean failed;
    private boolean switched;

    public CreatePredictionTestPresenter() {
        succeeded = false;
        failed = false;
        switched = false;
    }

    @Override
    public void prepareSuccessView(CreatePredictionOutputData result) {
        succeeded = true;
    }

    @Override
    public void prepareFailView(String result){
        failed = true;
    }

    @Override
    public void switchToDashboardView(){
        switched = true;
    }

    public boolean predictionPassed(){
        return succeeded && !failed && !switched;
    }
    public boolean predictionFailed(){
        return !succeeded && failed && !switched;
    }

}
