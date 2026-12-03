package use_case.friend_request;

// Defines operations users can request (via controller)

public interface FriendRequestInputBoundary {
    void execute(FriendRequestInputData input);
    void switchToListView();
}
