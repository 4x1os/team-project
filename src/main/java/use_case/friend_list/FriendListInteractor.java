package use_case.friend_list;
import data_access.FileUserFriendshipsDataAccessObject;
import entity.User;
import java.util.ArrayList;

public class FriendListInteractor implements FriendListInputBoundary {
    private final FileUserFriendshipsDataAccessObject userfriendDAO;
    private final FriendListOutputBoundary outputBoundary;

    public FriendListInteractor(
            FileUserFriendshipsDataAccessObject userfriendDAO,
            FriendListOutputBoundary outputBoundary) {
        this.userfriendDAO = userfriendDAO;
        this.outputBoundary = outputBoundary;
    }

    @Override
    public void execute(FriendListInputData input) {
        ArrayList<User> friends = this.userfriendDAO.getFriendList();
        FriendListOutputData outputData = new FriendListOutputData(friends);
        this.outputBoundary.prepareSuccessView(outputData);
    }

    @Override
    public void switchToRequestView() { outputBoundary.switchToRequestView(); }
}