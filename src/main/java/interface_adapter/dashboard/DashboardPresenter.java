package interface_adapter.dashboard;

import use_case.fetch_predictions.FetchPredictionsOutputBoundary;
import use_case.fetch_predictions.FetchPredictionsOutputData;
import view.DashboardView;

public class DashboardPresenter implements FetchPredictionsOutputBoundary {

    private final DashboardViewModel dashboardViewModel;

    public DashboardPresenter(DashboardViewModel dashboardViewModel){
        this.dashboardViewModel = dashboardViewModel;
    }

    @Override
    public void prepareSuccessView(FetchPredictionsOutputData outputData){
        final DashboardState state = dashboardViewModel.getState();

        state.setPredictions(outputData.getPredictions());

        dashboardViewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage){ System.out.println("error?");}
}
