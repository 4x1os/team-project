package use_case.friend_request.send_friend_request;

import app.CurrentUser;

/**
 * Contains methods the controller is allowed to call.
 */
public interface SendFriendRequestInputBoundary {
    void execute(CurrentUser currentUser, SendFriendRequestInputData inputData);
}
