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
    public void setMessage(String message) { this.message = message; }

    public void firePropertyChanged() {
        support.firePropertyChange("message", null, message);
    }

    public ArrayList<User> getIncomingRequests() { return new ArrayList<>(this.incomingRequests); };
    public void setIncomingRequests(ArrayList<User> incomingRequests) { this.incomingRequests = incomingRequests; }
    public ArrayList<User> getPendingRequests() { return new ArrayList<>(this.pendingRequests); }
    public void setPendingRequests(ArrayList<User> pendingRequests) { this.pendingRequests = pendingRequests; }
    public void setAllUsers(ArrayList<String> allUsers) { this.allUsers = allUsers; }
    public ArrayList<String> getAllUsers() { return new ArrayList<>(this.allUsers); }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}