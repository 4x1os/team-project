package use_case.friend_request.send_friend_request;

/**
 * Contains methods the controller is allowed to call.
 */
public interface SendFriendRequestInputBoundary {
    void execute(SendFriendRequestInputData inputData);
}
