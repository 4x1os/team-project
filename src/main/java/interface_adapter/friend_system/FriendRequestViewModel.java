package interface_adapter.friend_system;

import entity.User;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;

public class FriendRequestViewModel {
    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    public void firePropertyChanged() {
        support.firePropertyChange("incomingRequests", null, incomingRequests);
        support.firePropertyChange("outgoingRequests", null, outgoingRequests);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}
// TODO: fi x, add listener for accepting/rejecting friend requests