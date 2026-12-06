package use_case.friend_request.search_all_users;

public interface SearchAllUsersOutputBoundary {
    void prepareSuccessView(SearchAllUsersOutputData outputData);
    void prepareFailView();
}
