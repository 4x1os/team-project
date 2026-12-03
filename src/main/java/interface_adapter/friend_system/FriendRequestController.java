package interface_adapter.friend_system;
import use_case.friend_request.FriendRequestInputBoundary;
import use_case.friend_request.FriendRequestInputData;
import use_case.friend_request.FriendRequestInteractor;

public class FriendRequestController {
    private final FriendRequestInputBoundary inputBoundary;

    public FriendRequestController(FriendRequestInputBoundary inputBoundary) {
        this.inputBoundary = inputBoundary;
    }

    public void execute() {
        FriendRequestInputData inputData = new FriendRequestInputData();
        inputBoundary.execute(inputData);
    }

    public void switchToListView() { inputBoundary.switchToListView(); }
}
