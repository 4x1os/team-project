package interface_adapter.friend_system;

import entity.User;
import java.util.ArrayList;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class FriendListViewModel {

    private ArrayList<User> friends = new ArrayList<>();
    public static final String VIEW_NAME = "friend list";
    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    public ArrayList<User> getFriends() { return friends; }

    public void setFriends(ArrayList<User> friends) {
        ArrayList<User> oldList = this.friends;
        this.friends = new ArrayList<>(friends);
        support.firePropertyChange("friends", oldList, this.friends);
    }

    public void addFriend(User u) {
        friends.add(u);
        firePropertyChanged();
    }
    public void removeFriend(User u) {
        friends.remove(u);
        firePropertyChanged();
    }
    public void clearFriends() {
        friends.clear();
        firePropertyChanged();
    }

    public void firePropertyChanged() {
        support.firePropertyChange("friends", null, friends);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}