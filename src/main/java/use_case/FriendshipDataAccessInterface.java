package use_case;

import com.google.cloud.firestore.DocumentSnapshot;
import entity.User;
import java.util.ArrayList;

public interface FriendshipDataAccessInterface {
    DocumentSnapshot getUserFriendshipData(String name);
    ArrayList<String> getStringList(String username, String field);
    ArrayList<User> stringListtoUserList(ArrayList<String> names);
    boolean checkUserExists(String name);
    void addNewUser(String name);
    ArrayList<User> getFriendList();
    boolean friendExists(String name);
    ArrayList<User> getIncomingRequests();
    Boolean incomingRequestExists(String sender);
    ArrayList<User> getPendingRequests();
    Boolean pendingRequestExists(String recipient);
    void createRequest(String recipient);
    void deletePendingRequest(String recipient);
    void deleteIncomingRequest(String sender);
    void acceptIncomingRequest(String sender);
    void setCurrUser(String u);
}