package use_case.friend_request;
import entity.User;
import java.util.ArrayList;

public interface FriendRequestDataInterface {
    ArrayList<User> getIncomingRequests();
    ArrayList<User> getPendingRequests();
    Boolean pendingRequestExists(String name);
    Boolean incomingRequestExists(String name);
    void createRequest(String name);
    void deleteRequest(String name);
}
