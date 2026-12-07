package interface_adapter.friend_system;
import interface_adapter.ViewManagerModel;
import use_case.friend_list.FriendListInputBoundary;
import use_case.friend_list.FriendListInputData;
import interface_adapter.dashboard.DashboardViewModel;
import view.DashboardView;

public class FriendListController {
    private final FriendListInputBoundary interactor; // for the sake oc clean architeucr
    private ViewManagerModel viewManagerModel;

    public FriendListController(
            FriendListInputBoundary interactor,
            ViewManagerModel viewManagerModel
    ) {
        this.interactor = interactor;
        this.viewManagerModel = viewManagerModel;
    }

    public void execute() {
        FriendListInputData inputData = new FriendListInputData(); // for clean archietecture, doesnt acc get caleld
        interactor.execute(inputData);
    }

    public void switchToRequestView() {
        viewManagerModel.setState(FriendRequestViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

    public void switchToDashboardView() {
        viewManagerModel.setState(DashboardViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

}