package interface_adapter.friend_system;
import app.CurrentUser;
import data.FileUserFriendshipsDataAccessObject;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputBoundary;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputData;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputData;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestInputBoundary;

public class FriendRequestController {
    private final AcceptFriendRequestInputBoundary acceptInputBoundary;
    private final CancelFriendRequestInputBoundary cancelInputBoundary;
    private final RejectFriendRequestInputBoundary rejectInputBoundary;
    private final SendFriendRequestInputBoundary sendInputBoundary;
    private final CurrentUser currentUser;

    public FriendRequestController(
            AcceptFriendRequestInputBoundary acceptInputBoundary,
            CancelFriendRequestInputBoundary cancelInputBoundary,
            RejectFriendRequestInputBoundary rejectInputBoundary,
            SendFriendRequestInputBoundary sendInputBoundary,
            CurrentUser currentUser) {
        this.acceptInputBoundary = acceptInputBoundary;
        this.cancelInputBoundary = cancelInputBoundary;
        this.rejectInputBoundary = rejectInputBoundary;
        this.sendInputBoundary = sendInputBoundary;
        this.currentUser = currentUser;
    }

    public void accept(String sender) {
        AcceptFriendRequestInputData input =
                new AcceptFriendRequestInputData(currentUser, sender);
        acceptInputBoundary.execute(input);
    }

    public void cancel(String recipient) {
        CancelFriendRequestInputData input =
                new CancelFriendRequestInputData(currentUser, recipient);
        cancelInputBoundary.execute(input);
    }

    public void reject(String sender) {
        RejectFriendRequestInputBoundary input =
                new RejectFriendRequestInputBoundary(currentUser, sender);
        rejectInputBoundary.execute(input);
    }

    public void send(String recipient) {
        SendFriendRequestInputBoundary input =
                new SendFriendRequestInputBoundary(currentUser, recipient);
        sendInputBoundary.execute(input);
    }
//
//    public void switchToListView() { inputBoundary.switchToListView(); }
}
