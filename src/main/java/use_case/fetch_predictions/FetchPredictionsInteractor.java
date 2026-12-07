package use_case.fetch_predictions;


import entity.Prediction;

import java.util.List;

public class FetchPredictionsInteractor implements FetchPredictionsInputBoundary {
    private final FetchPredictionsOutputBoundary dashboardPresenter;
    private final FetchPredictionsDataAccessInterface fetchPredictionsDataAccessObject;


    public FetchPredictionsInteractor(FetchPredictionsOutputBoundary dashboardPresenter, FetchPredictionsDataAccessInterface fetchPredictionsDataAccessObject){
        this.dashboardPresenter = dashboardPresenter;
        this.fetchPredictionsDataAccessObject = fetchPredictionsDataAccessObject;
    }

    @Override
    public void execute(FetchPredictionsInputData fetchPredictionsInputData){

        try {
            List<Prediction> results = fetchPredictionsDataAccessObject.fetch();
            dashboardPresenter.prepareSuccessView(new FetchPredictionsOutputData(results));
        } catch (RuntimeException ex) {
            dashboardPresenter.prepareFailView("Could not load predictions");
        }

    }

    public void switchToCreatePredictionView(){
        dashboardPresenter.switchToCreatePredictionView();
    }

    public void switchToLoginView() {
        dashboardPresenter.switchToLoginView();
    }


}
