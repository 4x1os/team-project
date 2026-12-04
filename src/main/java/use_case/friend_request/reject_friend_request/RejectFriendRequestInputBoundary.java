package use_case.friend_request.reject_friend_request;

import app.CurrentUser;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputData;

public interface RejectFriendRequestInputBoundary {
    void execute(CurrentUser uesr, RejectFriendRequestInputData inputData);
}
