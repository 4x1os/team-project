package interface_adapter.friend_system;
import interface_adapter.ViewManagerModel;
import use_case.friend_list.FriendListInputBoundary;
import use_case.friend_list.FriendListInputData;

public class FriendListController {
    private final FriendListInputBoundary inputBoundary; // for the sake oc clean architeucr
    private ViewManagerModel viewManagerModel;

    public FriendListController(
            FriendListInputBoundary inputBoundary,
            ViewManagerModel viewManagerModel) {
        this.inputBoundary = inputBoundary;
        this.viewManagerModel = viewManagerModel;
    }

    public void execute() {
        FriendListInputData inputData = new FriendListInputData(); // for clean archietecture, doesnt acc get caleld
        inputBoundary.execute(inputData);
    }

    public void switchToRequestView() {
        viewManagerModel.setState(FriendRequestViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

}
