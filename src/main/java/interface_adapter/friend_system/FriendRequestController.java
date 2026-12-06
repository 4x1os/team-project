package interface_adapter.friend_system;
import app.CurrentUser;
import interface_adapter.ViewManagerModel;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputBoundary;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputData;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputData;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputBoundary;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputData;
import use_case.friend_request.search_all_users.SearchAllUsersInputBoundary;
import use_case.friend_request.search_all_users.SearchAllUsersInputData;
import use_case.friend_request.send_friend_request.SendFriendRequestInputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestInputData;

public class FriendRequestController {
    private final SearchAllUsersInputBoundary searchAllInputBoundary;
    private final AcceptFriendRequestInputBoundary acceptInputBoundary;
    private final CancelFriendRequestInputBoundary cancelInputBoundary;
    private final RejectFriendRequestInputBoundary rejectInputBoundary;
    private final SendFriendRequestInputBoundary sendInputBoundary;
    private final CurrentUser currentUser;
    private final ViewManagerModel viewManagerModel;

    public FriendRequestController(
            SearchAllUsersInputBoundary searchAllInputBoundary,
            AcceptFriendRequestInputBoundary acceptInputBoundary,
            CancelFriendRequestInputBoundary cancelInputBoundary,
            RejectFriendRequestInputBoundary rejectInputBoundary,
            SendFriendRequestInputBoundary sendInputBoundary,
            CurrentUser currentUser, ViewManagerModel viewManagerModel) {
        this.searchAllInputBoundary = searchAllInputBoundary;
        this.acceptInputBoundary = acceptInputBoundary;
        this.cancelInputBoundary = cancelInputBoundary;
        this.rejectInputBoundary = rejectInputBoundary;
        this.sendInputBoundary = sendInputBoundary;
        this.currentUser = currentUser;
        this.viewManagerModel = viewManagerModel;
    }

    public void searchExecute() {
        SearchAllUsersInputData input =
                new SearchAllUsersInputData()...
        searchAllInputBoundary.execute(input)
    }

    public void accept(String sender) {
        AcceptFriendRequestInputData input =
                new AcceptFriendRequestInputData(currentUser.getUsername(), sender);
        acceptInputBoundary.execute(input);
    }

    public void cancel(String recipient) {
        CancelFriendRequestInputData input =
                new CancelFriendRequestInputData(currentUser.getUsername(), recipient);
        cancelInputBoundary.execute(currentUser, input);
    }

    public void reject(String sender) {
        RejectFriendRequestInputData input =
                new RejectFriendRequestInputData(currentUser.getUsername(), sender);
        rejectInputBoundary.execute(currentUser, input);
    }

    public void send(String recipient) {
        SendFriendRequestInputData input =
                new SendFriendRequestInputData(currentUser.getUsername(), recipient);
        sendInputBoundary.execute(currentUser, input);
    }

    public void switchToListView() {
        viewManagerModel.setState(FriendListViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
