package use_case.friend_request.send_friend_request;

public class SendFriendRequestInputData {
    private final String currentUser;
    private final String recipient;

    public SendFriendRequestInputData(String currentUser, String recipient) {
        this.currentUser = currentUser;
        this. recipient = recipient;
    }
    public String getRecipient() { return this.recipient; }
    public String getCurrentUser() { return this.currentUser; }
}
