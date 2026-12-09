package use_case.friend_request.reject_friend_request;

public interface RejectFriendRequestDataInterface {
    Boolean incomingRequestExists(String sender);
    void deleteIncomingRequest(String sender);
}
