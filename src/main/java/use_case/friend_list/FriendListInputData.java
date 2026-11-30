package use_case.friend_list;
import entity.FriendManager;
import entity.User;
import java.util.ArrayList;

public class FriendListInputData {
    private FriendManager friendmanager;

    // TODO: need way to retriveve user object using username str only
    //  - keep using object for now tho ig
    public FriendListInputData(User u) {
        this.friendmanager = u.getFriendManager();
    }

    public ArrayList<User> getFriendList() {
        return this.friendmanager.getFriendList();
    }
}
