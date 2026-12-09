package use_case.friend_list;
import entity.User;
import java.util.ArrayList;

public class FriendListOutputData {
    private final ArrayList<User> friends;

    public FriendListOutputData(ArrayList<User> friends) { this.friends = friends; }
    public ArrayList<User> getFriends() { return friends; }

}
