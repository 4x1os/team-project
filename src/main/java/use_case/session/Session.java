package use_case.session;

import use_case.FriendshipDataAccessInterface;

public class Session implements SessionState {
    private String username = "";
    private FriendshipDataAccessInterface friendDAO;

    @Override
    public String getUsername() { return this.username; }

    @Override
    public void setUsername(String username) { this.username = username; }

    @Override
    public void clearUsername() {this.username = ""; }

    @Override
    public void setFriendDAO(FriendshipDataAccessInterface friendDAO) {
        this.friendDAO = friendDAO;
    }

    @Override
    public void updateFriendDAO(String u) {
        this.friendDAO.setCurrUser(u);
    }
}
