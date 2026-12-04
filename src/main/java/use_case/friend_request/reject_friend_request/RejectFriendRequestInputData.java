package use_case.friend_request.reject_friend_request;

public class RejectFriendRequestInputData {
    private final String username;
    private final String sender;

    public RejectFriendRequestInputData(String username, String sender) {
        this.username = username;
        this.sender = sender;
    }

    public String getSender() { return sender; }
    public String getUsername() { return username; }
}
