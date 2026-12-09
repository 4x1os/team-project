package use_case.friend_list;
import data_access.FriendshipDataAccessObject;
import entity.User;
import java.util.ArrayList;

/**
 * Interactor for the friend list use case.
 * Fetches the current user's friends from the database and passes that
 * on to the presenter.
 */
public class FriendListInteractor implements FriendListInputBoundary {
    private final FriendshipDataAccessObject userfriendDAO;
    private final FriendListOutputBoundary outputBoundary;

    /**
     * Initialise a new interactor object.
     */
    public FriendListInteractor(
            FriendshipDataAccessObject userfriendDAO,
            FriendListOutputBoundary outputBoundary) {
        this.userfriendDAO = userfriendDAO;
        this.outputBoundary = outputBoundary;
    }

    /**
     * Retrieves the current user's friend list.
     * Creates a new output data instance and passes it to controller.
     */
    @Override
    public void execute(FriendListInputData input) {
        ArrayList<User> friends = this.userfriendDAO.getFriendList();
        FriendListOutputData outputData = new FriendListOutputData(friends);
        this.outputBoundary.prepareSuccessView(outputData);
    }
}