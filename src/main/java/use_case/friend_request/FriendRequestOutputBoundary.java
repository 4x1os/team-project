package use_case.friend_request;

public interface FriendRequestOutputBoundary {
    void prepareSuccessView(FriendRequestOutputData outputData);
    void prepareFailView(String error);
    void switchToFriendListView();
}
