package use_case.friend_request.accept_friend_request;

import entity.User;

import java.util.ArrayList;

public interface AcceptFriendRequestDataInterface {
    Boolean incomingRequestExists(String sender);
    void deleteIncomingRequest(String sender);
    void acceptIncomingRequest(String name);
    ArrayList<User> getIncomingRequests();
    ArrayList<User> getPendingRequests();
}
