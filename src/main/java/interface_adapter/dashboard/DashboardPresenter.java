package interface_adapter.dashboard;

import interface_adapter.ViewManagerModel;
import interface_adapter.create_prediction.CreatePredictionViewModel;
import interface_adapter.friend_system.FriendListViewModel;
import interface_adapter.login.LoginViewModel;
import use_case.delete_prediction.DeletePredictionOutputBoundary;
import use_case.delete_prediction.DeletePredictionOutputData;
import use_case.fetch_predictions.FetchPredictionsOutputBoundary;
import use_case.fetch_predictions.FetchPredictionsOutputData;
import use_case.vote_prediction.VotePredictionOutputBoundary;
import use_case.vote_prediction.VotePredictionOutputData;
import javax.swing.SwingUtilities;

public class DashboardPresenter implements FetchPredictionsOutputBoundary, DeletePredictionOutputBoundary, VotePredictionOutputBoundary {

    private final Runnable refresh;
    private final DashboardViewModel dashboardViewModel;
    private final ViewManagerModel viewManagerModel;

    public DashboardPresenter(DashboardViewModel dashboardViewModel, ViewManagerModel viewManagerModel){
        this(dashboardViewModel, viewManagerModel, () -> { });
    }

    public DashboardPresenter(DashboardViewModel dashboardViewModel, ViewManagerModel viewManagerModel, Runnable refresh) {
        this.refresh = refresh;
        this.dashboardViewModel = dashboardViewModel;
        this.viewManagerModel = viewManagerModel;
    }

    @Override
    public void prepareSuccessView(FetchPredictionsOutputData outputData){
        if (!SwingUtilities.isEventDispatchThread()) { SwingUtilities.invokeLater(() -> prepareSuccessView(outputData)); return; }
        final DashboardState state = dashboardViewModel.getState();

        state.setTitles(outputData.getTitles());
        state.setDescriptions(outputData.getDescriptions());
        state.setOptionTitles(outputData.getOptionTitles());
        state.setOptionVotes(outputData.getOptionVotes());
        state.setOptionVoteCounts(outputData.getOptionVoteCounts());
        state.setAuthors(outputData.getAuthors());



        dashboardViewModel.notifyStateChanged();
    }

    @Override
    public void prepareSuccessView(DeletePredictionOutputData outputData){

    }

    @Override
    public void prepareFailView(String errorMessage){
        if (!SwingUtilities.isEventDispatchThread()) { SwingUtilities.invokeLater(() -> prepareFailView(errorMessage)); return; }
        final DashboardState dashboardState = dashboardViewModel.getState();

        dashboardState.setFetchError(errorMessage);

        dashboardViewModel.notifyStateChanged();
    }


    @Override
    public void prepareSuccessView(VotePredictionOutputData outputData) {
        refresh.run();
        SwingUtilities.invokeLater(() -> {
            dashboardViewModel.getState().setTBucks(outputData.getBalance());
            dashboardViewModel.notifyStateChanged();
        });
    }

    public void switchToLoginView(){
        viewManagerModel.setState(LoginViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

    public void switchToCreatePredictionView(){
        viewManagerModel.setState(CreatePredictionViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

    public void switchToFriendListView(){
        viewManagerModel.setState(FriendListViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
