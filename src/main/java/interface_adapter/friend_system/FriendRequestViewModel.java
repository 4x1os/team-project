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

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) { this.message = message; }

    public void firePropertyChanged() {
        support.firePropertyChange("message", null, message);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}