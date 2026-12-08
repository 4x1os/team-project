package interface_adapter.friend_system;
import interface_adapter.ViewManagerModel;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputBoundary;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputData;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputData;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputBoundary;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputData;
import use_case.friend_request.send_friend_request.SendFriendRequestInputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestInputData;
import use_case.session.Session;

public class FriendRequestController {
    private final AcceptFriendRequestInputBoundary acceptInputBoundary;
    private final CancelFriendRequestInputBoundary cancelInputBoundary;
    private final RejectFriendRequestInputBoundary rejectInputBoundary;
    private final SendFriendRequestInputBoundary sendInputBoundary;
    private final ViewManagerModel viewManagerModel;
    private final Session session;

    public FriendRequestController(
            AcceptFriendRequestInputBoundary acceptInputBoundary,
            CancelFriendRequestInputBoundary cancelInputBoundary,
            RejectFriendRequestInputBoundary rejectInputBoundary,
            SendFriendRequestInputBoundary sendInputBoundary,
            ViewManagerModel viewManagerModel,
            Session session
        ) {
        this.acceptInputBoundary = acceptInputBoundary;
        this.cancelInputBoundary = cancelInputBoundary;
        this.rejectInputBoundary = rejectInputBoundary;
        this.sendInputBoundary = sendInputBoundary;
        this.viewManagerModel = viewManagerModel;
        this.session = session;
    }

    public void accept(String sender) {
        String currentUser = this.session.getUsername();
        AcceptFriendRequestInputData input =
                new AcceptFriendRequestInputData(currentUser, sender);
        acceptInputBoundary.execute(input);
    }

    public void cancel(String recipient) {
        String currentUser = this.session.getUsername();
        CancelFriendRequestInputData input =
                new CancelFriendRequestInputData(currentUser, recipient);
        cancelInputBoundary.execute(input);
    }

    public void reject(String sender) {
        String currentUser = this.session.getUsername();
        RejectFriendRequestInputData input =
                new RejectFriendRequestInputData(currentUser, sender);
        rejectInputBoundary.execute(input);
    }

    public void send(String recipient) {
        String currentUser = this.session.getUsername();
        SendFriendRequestInputData input =
                new SendFriendRequestInputData(currentUser, recipient);
        sendInputBoundary.execute(input);
    }

    public void switchToListView() {
        viewManagerModel.setState(FriendListViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
