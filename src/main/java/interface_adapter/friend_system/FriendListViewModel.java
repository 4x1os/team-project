package interface_adapter.friend_system;

import entity.User;
import java.util.ArrayList;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class FriendListViewModel {

    private ArrayList<User> friends = new ArrayList<>();

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    public ArrayList<User> getFriends() { return friends; }

    public void setFriends(ArrayList<User> friends) { this.friends = new ArrayList<>(friends); }

    public void firePropertyChanged() {
        support.firePropertyChange("friends", null, friends);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}