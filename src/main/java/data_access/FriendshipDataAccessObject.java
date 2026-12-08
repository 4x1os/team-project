package data_access;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.FieldValue;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteBatch;
import entity.User;
import use_case.FriendshipDataAccessInterface;
import use_case.friend_list.FriendListDataInterface;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestDataInterface;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestDataInterface;
import use_case.friend_request.reject_friend_request.RejectFriendRequestDataInterface;
import use_case.friend_request.send_friend_request.SendFriendRequestDataInterface;
import use_case.session.Session;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class FriendshipDataAccessObject implements
        SendFriendRequestDataInterface,
        CancelFriendRequestDataInterface,
        AcceptFriendRequestDataInterface,
        RejectFriendRequestDataInterface,
        FriendListDataInterface,
        FriendshipDataAccessInterface {
    private static final String FRIENDSHIPS = "friendships";
    private final Firestore database;
    private final UserDataAccess userdataDAO;
    private final Session session;

    public FriendshipDataAccessObject(Firestore database, UserDataAccess userDAO, Session session) {
        this.database = database;
        this.userdataDAO = userDAO;
        this.session = session;
    }

    public String getCurrUser() {
        String u = session.getUsername();
        if (u == null || u.isBlank()) { throw new IllegalStateException("No user logged in"); }
        return u;
    }

    public void setCurrUser(String u) {
        session.setUsername(u);
    }

    public UserDataAccess getUserdataDAO() { return this.userdataDAO; }

    /**
     * Returns the user's friendship details (friend list, pending requests, incoming requests)
     * based on their username.
     */
    public DocumentSnapshot getUserFriendshipData(String name) {
        try {
            DocumentSnapshot doc = database.collection(FRIENDSHIPS).document(name).get().get();
            if (!doc.exists()) {
                throw new IllegalArgumentException("Could not find user " + name);
            }
            return doc;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(
                    "Lookup interrupted", e);
        } catch (ExecutionException e) {
            throw new RuntimeException(
                    "Could not retrieve friendship data", e);
        }
    }

    public ArrayList<String> getStringList(String username, String field) {
        DocumentSnapshot doc = getUserFriendshipData(username);
        List<String> list = (List<String>) doc.get(field);
        if (list == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(list);
    }

    public ArrayList<User> stringListtoUserList(ArrayList<String> names) {
        ArrayList<User> users = new ArrayList<>();
        for (String u : names) {
            User user = userdataDAO.getUser(u);
            if (user != null) {
                users.add(user);
            }
        }
        return users;
    }

    public boolean checkUserExists(String name) {
        try {
            return database.collection(FRIENDSHIPS)
                    .document(name)
                    .get()
                    .get()
                    .exists();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(
                    "Lookup interrupted", e);
        } catch (ExecutionException e) {
            throw new RuntimeException(
                    "Lookup failed", e);
        }
    }

    public void addNewUser(String name) {
        if (checkUserExists(name)) {
            return;
        }
        Map<String, Object> data = new HashMap<>();
        data.put("username", name);
        data.put("friendlist", new ArrayList<String>());
        data.put("pendingRequests", new ArrayList<String>());
        data.put("incomingRequests", new ArrayList<String>());
        try {
            database.collection(FRIENDSHIPS).document(name).create(data).get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Could not save user", e);
        }
    }

    public ArrayList<User> getFriendList() {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        ArrayList<String> list =
                getStringList(currUser, "friendlist");
        return stringListtoUserList(list);
    }

    public boolean friendExists(String name) {
        String currUser = this.getCurrUser();
        ArrayList<String> list =
                getStringList(currUser, "friendlist");
        return list.contains(name);

    }

    public ArrayList<User> getIncomingRequests() {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        ArrayList<String> list =
                getStringList(currUser, "incomingRequests");
        return stringListtoUserList(list);
    }

    public Boolean incomingRequestExists(String sender) {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        ArrayList<String> list =
                getStringList(currUser, "incomingRequests");
        return list.contains(sender);
    }

    public ArrayList<User> getPendingRequests() {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        ArrayList<String> list =
                getStringList(currUser, "pendingRequests");
        return stringListtoUserList(list);
    }

    public Boolean pendingRequestExists(String recipient) {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        ArrayList<String> list = getStringList(currUser, "pendingRequests");
        return list.contains(recipient);
    }

    public void createRequest(String recipient) {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!userdataDAO.usernameExists(recipient)) {
            throw new IllegalArgumentException("recipient does not exist");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        if (!checkUserExists(recipient)) {
            throw new IllegalStateException("recipient's document does not exist in the database " + recipient);
        }
        WriteBatch batch = database.batch();
        batch.update(
                database.collection(FRIENDSHIPS).document(currUser),
                "pendingRequests",
                FieldValue.arrayUnion(recipient)
        );
        batch.update(
                database.collection(FRIENDSHIPS).document(recipient),
                "incomingRequests",
                FieldValue.arrayUnion(currUser)
        );
        commitBatch(batch, "failed to create request");

    }

    public void deletePendingRequest(String recipient) {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        if (!userdataDAO.usernameExists(recipient)) {
            throw new IllegalArgumentException("recipient does not exist");
        }
        if (!checkUserExists(recipient)) {
            throw new IllegalStateException("recipient's document does not exist in the database " + recipient);
        }
        WriteBatch batch = database.batch();
        batch.update(
                database.collection(FRIENDSHIPS).document(currUser),
                "pendingRequests",
                FieldValue.arrayRemove(recipient)
        );
        batch.update(
                database.collection(FRIENDSHIPS).document(recipient),
                "incomingRequests",
                FieldValue.arrayRemove(currUser)
        );
        commitBatch(batch, "failed to cancel request");
    }

    public void deleteIncomingRequest(String sender) {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        if (!userdataDAO.usernameExists(sender)) {
            throw new IllegalArgumentException("sender does not exist");
        }
        if (!checkUserExists(sender)) {
            throw new IllegalStateException("recipient's document does not exist in the database " + sender);
        }
        WriteBatch batch = database.batch();
        batch.update(
                database.collection(FRIENDSHIPS).document(sender),
                "pendingRequests",
                FieldValue.arrayRemove(currUser)
        );
        batch.update(
                database.collection(FRIENDSHIPS).document(currUser),
                "incomingRequests",
                FieldValue.arrayRemove(sender)
        );
        commitBatch(batch, "failed to delete incoming request");
    }

    public void acceptIncomingRequest(String sender) {
        String currUser = this.getCurrUser();
        if (currUser == null || currUser.isBlank()) {
            throw new IllegalStateException("current user not properly set");
        }
        if (!checkUserExists(currUser)) {
            throw new IllegalStateException("current user's document does not exist in the database " + currUser);
        }
        if (!userdataDAO.usernameExists(sender)) {
            throw new IllegalArgumentException("sender does not exist");
        }
        if (!checkUserExists(sender)) {
            throw new IllegalStateException("recipient's document does not exist in the database " + sender);
        }
        WriteBatch batch = database.batch();
        batch.update(
                database.collection(FRIENDSHIPS).document(currUser),
                "friendlist",
                FieldValue.arrayUnion(sender)
        );
        batch.update(
                database.collection(FRIENDSHIPS).document(sender),
                "friendlist",
                FieldValue.arrayUnion(currUser)
        );
        batch.update(
                database.collection(FRIENDSHIPS).document(sender),
                "pendingRequests",
                FieldValue.arrayRemove(currUser)
        );
        batch.update(
                database.collection(FRIENDSHIPS).document(currUser),
                "incomingRequests",
                FieldValue.arrayRemove(sender)
        );
        commitBatch(batch, "failed to add friend");
    }

    private void commitBatch(WriteBatch batch, String message) {
        try {
            batch.commit().get();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(message, e);

        } catch (ExecutionException e) {
            throw new RuntimeException(message, e);
        }
    }
}