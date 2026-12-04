package use_case.friend_request.accept_friend_request;

public interface AcceptFriendRequestDataInterface {
    Boolean incomingRequestExists(String sender);
    void deleteIncomingRequest(String sender);
    void addFriend(String name);
}
