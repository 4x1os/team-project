package use_case.friend_request;
import use_case.friend_request.search_all_users.SearchAllUsersOutputData;

public interface FriendRequestOutputBoundary {
    void prepareSuccessView(FriendRequestOutputData outputData);
    void prepareFailView(String error);
    void switchToFriendListView();
}
