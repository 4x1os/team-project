package use_case.friend_request.cancel_friend_request;

public class CancelFriendRequestInputData {
    private final String currentUser;
    private final String recipient;

    public CancelFriendRequestInputData(String currentUser, String recipient) {
        this.currentUser = currentUser;
        this.recipient = recipient;
    }

    public String getCurrentUser() { return currentUser; }
    public String getRecipient() { return recipient; }
}
