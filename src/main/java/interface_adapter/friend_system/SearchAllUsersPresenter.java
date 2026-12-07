package interface_adapter.friend_system;
import use_case.friend_request.search_all_users.SearchAllUsersOutputBoundary;
import use_case.friend_request.search_all_users.SearchAllUsersOutputData;

public class SearchAllUsersPresenter implements SearchAllUsersOutputBoundary {
    private final FriendRequestViewModel viewModel;

    public SearchAllUsersPresenter(FriendRequestViewModel viewModel) { this.viewModel = viewModel; }

    @Override
    public void prepareSuccessView(SearchAllUsersOutputData outputData) {
        viewModel.setAllUsers(outputData.getAllUsers());
    }
}
