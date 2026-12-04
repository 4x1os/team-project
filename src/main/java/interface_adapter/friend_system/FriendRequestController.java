package interface_adapter.friend_system;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputBoundary;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestInputBoundary;

public class FriendRequestController {
    private final AcceptFriendRequestInputBoundary acceptInputBoundary;
    private final CancelFriendRequestInputBoundary cancelInputBoundary;
    private final RejectFriendRequestInputBoundary rejectInputBoundary;
    private final SendFriendRequestInputBoundary sendInputBoundary;


    public FriendRequestController(
            AcceptFriendRequestInputBoundary acceptInputBoundary,
            CancelFriendRequestInputBoundary cancelInputBoundary,
            RejectFriendRequestInputBoundary rejectInputBoundary,
            SendFriendRequestInputBoundary sendInputBoundary) {
        this.acceptInputBoundary = acceptInputBoundary;
        this.cancelInputBoundary = cancelInputBoundary;
        this.rejectInputBoundary = rejectInputBoundary;
        this.sendInputBoundary = sendInputBoundary;
    }

    public void execute(AcceptFriendRequestInputBoundary r) {
    }

    public void execute(CancelFriendRequestInputBoundary r) {

    }

    public void execute(RejectFriendRequestInputBoundary r) {

    }

    public void execute(SendFriendRequestInputBoundary r) {

    }
//
//    public void switchToListView() { inputBoundary.switchToListView(); }
}
