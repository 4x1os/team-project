package use_case.friend_request;
import entity.User;
import java.util.ArrayList;

public class FriendRequestOutputData {
    private final String message;
    private final ArrayList<User> incomingRequests;
    private final ArrayList<User> pendingRequests;

    public FriendRequestOutputData(
            String message,
            ArrayList<User> incomingRequests,
            ArrayList<User> pendingRequests
    ) {
        this.message = message;
        this.incomingRequests = new ArrayList<>(incomingRequests);
        this.pendingRequests = new ArrayList<>(pendingRequests);
    }
    public String getMessage() { return message; }

    public ArrayList<User> getIncomingRequests() { return incomingRequests; }

    public ArrayList<User> getPendingRequests() { return pendingRequests; }
}
