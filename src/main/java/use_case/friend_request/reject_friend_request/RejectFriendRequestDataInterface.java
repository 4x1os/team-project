package use_case.friend_request.reject_friend_request;

/**
 * Data interface determining functions interactor needs to reject a friend request.
 */
public interface RejectFriendRequestDataInterface {
    /**
     * Check if an incoming friend request from a sender exists in the current user's document record.
     */
    Boolean incomingRequestExists(String sender);

    /**
     * Deletes record of an incoming request from sender in both the current user's and
     * the sender's documents.
     */
    void deleteIncomingRequest(String sender);
}
