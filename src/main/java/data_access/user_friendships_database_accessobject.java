package data_access;
import entity.FriendRequest;
import entity.User;
import use_case.friend_list.FriendListDataInterface;
import use_case.friend_list.FriendListInputBoundary;
import use_case.friend_request.FriendRequestInputBoundary;

import use_case.friend_request.FriendRequestInterface;
import java.nio.file.Path;
import java.util.ArrayList;

// TODO: fix the style of the file name. i think something has to be capitalised idk
public class user_friendships_database_accessobject implements FriendRequestInterface, FriendListDataInterface {
    private final String currUser;
    public user_friendships_database_accessobject(String username) {
        this.currUser = username;
    }

    // check file exists, if not initialise file
    @Override
    public User getFriend(String username) {
        return null;
    }

    @Override
    public void addFriend(String username) {

    }

    @Override
    public void removeFriend(String username) {

    }

    @Override
    public ArrayList<User> getPendingRequests() {
        return null;
    }

    @Override
    public ArrayList<User> getIncomingRequests() {
        return null;
    }

    @Override
    public void cancelPendingRequest(String username) {

    }

    @Override
    public void acceptIncomingRequest(String username) {

    }

    @Override
    public void rejectIncomingRequest(String username) {

    }

    @Override
    public FriendRequest getPendingRequest(String username) {
        return null;
    }

    @Override
    public FriendRequest getIncomingRequest(String username) {
        return null;
    }
}
