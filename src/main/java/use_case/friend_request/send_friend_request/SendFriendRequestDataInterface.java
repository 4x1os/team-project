package use_case.friend_request.send_friend_request;

public interface SendFriendRequestDataInterface {
    void createRequest(String recipient);
    public boolean friendExists(String name);
}
