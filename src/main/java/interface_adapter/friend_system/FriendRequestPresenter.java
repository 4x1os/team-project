package interface_adapter.friend_system;
import interface_adapter.ViewManagerModel;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;
import use_case.friend_request.search_all_users.SearchAllUsersOutputData;

public class FriendRequestPresenter implements FriendRequestOutputBoundary
        {
    private final FriendRequestViewModel friendRequestViewModel;
    private final ViewManagerModel viewManagerModel;

    public FriendRequestPresenter(
            FriendRequestViewModel friendRequestViewModel,
            ViewManagerModel viewManagerModel
            ) {
        this.friendRequestViewModel = friendRequestViewModel;
        this.viewManagerModel = viewManagerModel;
    }

    @Override
    public void prepareSuccessView(FriendRequestOutputData outputData) {
        friendRequestViewModel.setMessage(outputData.getMessage());
        friendRequestViewModel.setIncomingRequests(outputData.getIncomingRequests());
        friendRequestViewModel.setPendingRequests(outputData.getPendingRequests());
        friendRequestViewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String error) {
        friendRequestViewModel.setMessage(error);
        friendRequestViewModel.firePropertyChanged();
    }

    @Override
    public void switchToFriendListView() {
        viewManagerModel.setState(FriendListViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
