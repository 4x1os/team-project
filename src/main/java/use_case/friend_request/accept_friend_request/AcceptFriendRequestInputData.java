package use_case.friend_request.accept_friend_request;
import app.CurrentUser;

public class AcceptFriendRequestInputData {
    private final String currentUser;
    private final String sender;

    public AcceptFriendRequestInputData(String currentUser, String sender) {
        this.currentUser = currentUser;
        this.sender = sender;
    }

    public String getCurrentUser() { return currentUser; }
    public String getSender() { return sender; }
}

