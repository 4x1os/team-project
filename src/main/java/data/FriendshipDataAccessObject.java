package data;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.FieldValue;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteBatch;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import entity.User;
import use_case.friend_list.FriendListDataInterface;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestDataInterface;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestDataInterface;
import use_case.friend_request.reject_friend_request.RejectFriendRequestDataInterface;
import use_case.friend_request.send_friend_request.SendFriendRequestDataInterface;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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
        FriendListDataInterface {
    private static final String FRIENDSHIPS = "friendships";
    private String currUser;
    private final Firestore database;
    private final UserDataAccessObject userdataDAO;


    public FriendshipDataAccessObject(Firestore database, UserDataAccessObject userDAO) {
        this.database = database;
        this.userdataDAO = userDAO;
    }

    public String getCurrUser() { return this.currUser; }

    public void setCurrUser(String u) {
        this.currUser = u;
    }

    public UserDataAccessObject getUserdataDAO() { return this.userdataDAO; }

//    /**
//     * The data recorded for each user.
//     * Each user has their respective FriendDetail object.
//     */
//    private class FriendDetails {
//        String username;
//        ArrayList<String> friendlist = new ArrayList<>();
//        ArrayList<String> pendingRequests = new ArrayList<>();
//        ArrayList<String> incomingRequests = new ArrayList<>();
//
//        public FriendDetails(String username) { this.username = username; }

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

    private ArrayList<String> getStringList(String username, String field) {
        DocumentSnapshot doc = getUserFriendshipData(username);
        List<String> list = (List<String>) doc.get(field);
        if (list == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(list);
    }

    private ArrayList<User> stringListtoUserList(ArrayList<String> names) {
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
        this.currUser = name;
        try {
           database.collection(FRIENDSHIPS).document(name).create(data).get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Could not save user", e);
        }
    }

    public ArrayList<User> getFriendList() {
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
        ArrayList<String> list =
                getStringList(currUser, "friendlist");
        return list.contains(name);

    }

    public ArrayList<User> getIncomingRequests() {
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