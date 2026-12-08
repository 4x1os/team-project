package use_case.session;

import use_case.FriendshipDataAccessInterface;

public interface SessionState {
    String getUsername();
    void setUsername(String username);
    void clearUsername(); // triggered on log out
    void setFriendDAO(FriendshipDataAccessInterface friendDAO);
    void updateFriendDAO(String username);
}