package use_case.friend_list;
import entity.User;
import java.util.ArrayList;

/**
 * Output data passed from interactor to presenter for the view friend list use case.
 */
public class FriendListOutputData {
    private final ArrayList<User> friends;

    /**
     * Constructs a new output data object.
     */
    public FriendListOutputData(ArrayList<User> friends) { this.friends = friends; }

    /**
     * Get the current user's friend list.
     * Returns an array of user objects.
     */
    public ArrayList<User> getFriends() { return friends; }

}
