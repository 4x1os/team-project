package use_case.friend_request;
import data_access.FileUserFriendshipsDataAccessObject;
import entity.User;
import entity.FriendRequest;
import use_case.friend_list.FriendListOutputBoundary;

public class FriendRequestInteractor implements FriendRequestInputBoundary {
    private final FileUserFriendshipsDataAccessObject userfriendDAO;
    private final FriendListOutputBoundary outputBoundary;

    public FriendRequestInteractor(FileUserFriendshipsDataAccessObject userfriendDAO, FriendListOutputBoundary outputBoundary) {
        this.userfriendDAO = userfriendDAO;
        this.outputBoundary = outputBoundary;
    }

    @Override
    public void execute(FriendRequestInputData input) {

    }

    @Override
    public void switchToListView() {

    }

    public void sendFriendRequest(FriendRequestInputData input) {
        FriendRequest request = new FriendRequest();
    }

    public void cancelFriendRequest(FriendRequestInputData input) {

    }

    public void acceptFriendRequest(FriendRequestInputData input) {

    }

    public void rejectFriendRequest(FriendRequestInputData input) {

    }
}
