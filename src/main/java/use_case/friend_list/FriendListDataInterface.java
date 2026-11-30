package use_case.friend_list;
import entity.User;

public interface FriendListDataInterface {
    User getFriend(String username);
    void addFriend(String username);
    void removeFriend(String username);
}
