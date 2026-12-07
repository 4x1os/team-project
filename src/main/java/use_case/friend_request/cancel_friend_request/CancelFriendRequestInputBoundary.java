package use_case.friend_request.cancel_friend_request;

import app.CurrentUser;

/**
 * Determines how interactor is allowed to operate on input data.
 */
public interface CancelFriendRequestInputBoundary {

    /**
     * Execute the use case to cancel a pending friend request.
     */
    void execute(CurrentUser currentUser, CancelFriendRequestInputData inputData);
}
