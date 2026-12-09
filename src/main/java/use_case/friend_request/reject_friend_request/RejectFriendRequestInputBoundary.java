package use_case.friend_request.reject_friend_request;
/**
 * Determines how interactor is allowed to operate on input data.
 */
public interface RejectFriendRequestInputBoundary {
    /**
     * Execute the use case to reject an incoming friend request.
     */
    void execute(RejectFriendRequestInputData inputData);
}
