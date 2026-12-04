package use_case.friend_request.accept_friend_request;
import app.CurrentUser;

public class AcceptFriendRequestInputData {
    private final CurrentUser currentUser;
    private String sender;

    public CurrentUser getCurrentUser() { return currentUser; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public AcceptFriendRequestInputData(CurrentUser currentUser, String sender) {
        this.currentUser = currentUser;
        this.sender = sender;
    }
}
