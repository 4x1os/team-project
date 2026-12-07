package use_case.friend_request.cancel_friend_request;

public interface CancelFriendRequestDataInterface {
    Boolean pendingRequestExists(String recipient);
    void deletePendingRequest(String recipient);
}
