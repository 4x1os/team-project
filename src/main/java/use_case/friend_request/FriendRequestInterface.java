package use_case.friend_request;
import entity.FriendRequest;
import entity.User;
import java.util.ArrayList;

public interface FriendRequestInterface {
    ArrayList<User> getPendingRequests();
    ArrayList<User> getIncomingRequests();
    void cancelPendingRequest(String username);
    void acceptIncomingRequest(String username);
    void rejectIncomingRequest(String username);
    FriendRequest getPendingRequest(String username);
    FriendRequest getIncomingRequest(String username);
}
