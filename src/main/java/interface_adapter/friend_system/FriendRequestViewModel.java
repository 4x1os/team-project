package interface_adapter.friend_system;

import entity.User;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;

public class FriendRequestViewModel {
    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);
    public static final String VIEW_NAME = "friend requests";
    private String message = "";
    private ArrayList<User> incomingRequests = new ArrayList<>();
    private ArrayList<User> pendingRequests = new ArrayList<>();
    private ArrayList<String> allUsers = new ArrayList<>();

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        String old = this.message;
        this.message = message;
        firePropertyChanged("message", old, message);
    }

    public ArrayList<User> getIncomingRequests() { return new ArrayList<>(this.incomingRequests); };
    public void setIncomingRequests(ArrayList<User> incomingRequests) {
        ArrayList<User> old = this.incomingRequests;
        this.incomingRequests = incomingRequests;
        firePropertyChanged("incomingRequests", old, incomingRequests);
    }

    public ArrayList<User> getPendingRequests() { return new ArrayList<>(this.pendingRequests); }
    public void setPendingRequests(ArrayList<User> pendingRequests) {
        ArrayList<User> old = this.pendingRequests;
        this.pendingRequests = pendingRequests;
        firePropertyChanged("pendingRequests", old, pendingRequests);
    }

    public ArrayList<String> getAllUsers() { return new ArrayList<>(this.allUsers); }
    public void setAllUsers(ArrayList<String> allUsers) {
        ArrayList<String> old = this.allUsers;
        this.allUsers = allUsers;
        firePropertyChanged("allUsers", old, allUsers);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
    public void firePropertyChanged(
            String propertyName,
            Object oldValue,
            Object newValue) {
        support.firePropertyChange(propertyName, oldValue, newValue);
    }
}