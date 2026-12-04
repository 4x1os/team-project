package interface_adapter.friend_system;
import interface_adapter.ViewManagerModel;
import interface_adapter.login.LoginViewModel;
import use_case.friend_list.FriendListOutputBoundary;
import use_case.friend_list.FriendListOutputData;

public class FriendListPresenter implements FriendListOutputBoundary {
    private final FriendListViewModel friendListViewModel;
    private final ViewManagerModel viewManagerModel;

    public FriendListPresenter(FriendListViewModel friendListViewModel, ViewManagerModel viewManagerModel) {
        this.friendListViewModel = friendListViewModel;
        this.viewManagerModel = viewManagerModel;
    }
    @Override
    public void prepareSuccessView(FriendListOutputData outputData) {
        friendListViewModel.setFriends(outputData.getFriends());
        friendListViewModel.firePropertyChanged();
    }

    @Override
    public void switchToRequestView() {
        viewManagerModel.setState(FriendRequestViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
