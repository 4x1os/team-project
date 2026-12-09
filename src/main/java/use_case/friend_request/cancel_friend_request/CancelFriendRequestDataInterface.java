package use_case.friend_request.cancel_friend_request;

/**
 * Data interface determining functions interactor needs to cancel a friend request.
 */
public interface CancelFriendRequestDataInterface {
    /**
     * Check if a pending friend request to a recipient exists in the current user's document record.
     */
    Boolean pendingRequestExists(String recipient);

    /**
     * Deletes record of a pending request to recipient in both the current user's and
     * the recipient's documents.
     */
    void deletePendingRequest(String recipient);
}
