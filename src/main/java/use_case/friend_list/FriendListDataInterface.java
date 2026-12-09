package use_case.friend_list;
import entity.User;
import java.util.ArrayList;

/**
 * Specifies what data the use case needs from the database to function.
 */
public interface FriendListDataInterface {

    /**
     * Return the current user's friend list.
     */
    ArrayList<User> getFriendList();
}
