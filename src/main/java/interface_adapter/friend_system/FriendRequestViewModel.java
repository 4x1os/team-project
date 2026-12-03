package interface_adapter.friend_system;

import entity.User;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;

public class FriendRequestViewModel {
    private ArrayList<User> incomingRequests = new ArrayList<>();
    private ArrayList<User> outgoingRequests = new ArrayList<>();
    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    public ArrayList<User> getIncomingRequests() { return incomingRequests; }

    public void setIncomingRequests(ArrayList<User> incoming) { this.incomingRequests = new ArrayList<>(incoming); }

    public ArrayList<User> getOutgoingRequests() { return outgoingRequests; }

    public void setOutgoingRequests(ArrayList<User> outgoing) { this.outgoingRequests = outgoing; }

    public void firePropertyChanged() {
        support.firePropertyChange("incomingRequests", null, incomingRequests);
        support.firePropertyChange("outgoingRequests", null, outgoingRequests);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}
