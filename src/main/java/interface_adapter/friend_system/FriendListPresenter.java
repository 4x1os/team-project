package interface_adapter.friend_system;
import use_case.friend_list.FriendListOutputBoundary;
import use_case.friend_list.FriendListOutputData;

public class FriendListPresenter implements FriendListOutputBoundary {
    private final FriendListViewModel friendListViewModel;

    public FriendListPresenter(FriendListViewModel friendListViewModel) {
        this.friendListViewModel = friendListViewModel;
    }
    @Override
    public void prepareSuccessView(FriendListOutputData outputData) {
        friendListViewModel.setFriends(outputData.getFriends());
        friendListViewModel.firePropertyChanged();
    }
}
