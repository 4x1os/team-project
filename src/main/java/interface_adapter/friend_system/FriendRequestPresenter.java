package interface_adapter.friend_system;
import interface_adapter.ViewManagerModel;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestOutputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestOutputBoundary;
import use_case.friend_request.reject_friend_request.RejectFriendRequestOutputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestOutputBoundary;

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
    }

    @Override
    public void prepareFailView(String error) {
        friendRequestViewModel.setMessage(error);
    }

    @Override
    public void switchToFriendListView() {
        viewManagerModel.setState(FriendListViewModel.VIEW_NAME);
        viewManagerModel.firePropertyChanged();
    }
}
