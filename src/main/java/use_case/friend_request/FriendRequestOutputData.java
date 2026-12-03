package use_case.friend_request;

import entity.User;

import java.util.ArrayList;

public class FriendRequestOutputData {
    private final ArrayList<User> incomingRequests;
    private final ArrayList<User> outgoingRequests;

    public FriendRequestOutputData(ArrayList<User> incoming, ArrayList<User> outgoing) {
        this.incomingRequests = incoming;
        this.outgoingRequests = outgoing;
    }

    public ArrayList<User> getIncomingRequests() { return this.incomingRequests; }
    public ArrayList<User> getOutgoingRequests() { return this.outgoingRequests; }
}
