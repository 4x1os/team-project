package use_case.friend_request.cancel_friend_request;

import app.CurrentUser;

public interface CancelFriendRequestInputBoundary {
    void execute(CurrentUser currentUser, CancelFriendRequestInputData inputData);

}
