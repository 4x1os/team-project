package interface_adapter.friend_system;
import use_case.friend_request.search_all_users.SearchAllUsersOutputBoundary;
import use_case.friend_request.search_all_users.SearchAllUsersOutputData;

public class SearchAllUsersPresenter implements SearchAllUsersOutputBoundary {
    @Override
    public void prepareSuccessView(SearchAllUsersOutputData outputData) {

    }

    @Override
    public void prepareFailView() {

    }
}
