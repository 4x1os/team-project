package data_access;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import entity.FriendRequest;
import entity.User;
import use_case.friend_list.FriendListDataInterface;
import use_case.friend_list.FriendListInputBoundary;
import use_case.friend_request.FriendRequestInputBoundary;
import use_case.friend_request.FriendRequestInterface;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import static java.nio.file.Files.createFile;
import temp_data_access_TAM.FileUserDataAccessObject;

// TODO: fix the style of the file name. i think something has to be capitalised idk
// TODO: exeption for when currUser does not exist in user database
public class user_friendships_database_accessobject implements FriendRequestInterface, FriendListDataInterface {
    private final String currUser;
    private final Gson gson;
    private final Path dataFilePath;
    public user_friendships_database_accessobject(String username, String filename) {
        this.currUser = username;
        this.gson = new GsonBuilder() .create();
        this.dataFilePath = Paths.get(filename);
        createFile();
    }

    /**
     * The data recorded for each user.
     * Each user has their respective FriendDetail object.
     */
    private static class FriendDetails {
        String username;
        ArrayList<String> friendlist = new ArrayList<>();
        ArrayList<String> pendingRequests = new ArrayList<>();
        ArrayList<String> incomingRequests = new ArrayList<>();

        FriendDetails(String username) {
            this.username = username;
        }
    }

    /**
     * Master list of the data recorded for each user (ie. all FriendDetails objects)
     */
    private static class Database {
        ArrayList<FriendDetails> MasterFriendData = new ArrayList<>();
    }

    /**
     * Creates file to store data in.
     */
    private void createFile() {
        try {
            if (dataFilePath.getParent() != null) {
                Files.createDirectories(dataFilePath.getParent());
            }
            if (!Files.exists(dataFilePath)) {
                updateDatabase(new Database());
            }
        } catch (IOException excep) {
            throw new RuntimeException("Could not create database", excep);
        }
    }

    /**
     * Saves the database as a JSON file.
     * Allows for persistent memory between sessions.
     */
    private void updateDatabase(Database base) {
        try (Writer writer = Files.newBufferedWriter(dataFilePath)){
            gson.toJson(base,writer); // i love you gson <3
        }catch (IOException excep) {
            throw new RuntimeException("Could not update database", excep);
        }
    }

    /**
     * Return database containing all the persistent friendship memory.
     * Loaded at the beginning of each user session.
     */
    private Database loadDatabase() {
        try (Reader reader = Files.newBufferedReader(dataFilePath)){
            Database base = gson.fromJson(reader, Database.class);
            if (base == null) {return new Database();}
            else { return base; }
        } catch (IOException excep) {
            throw new RuntimeException("Could not load database", excep);
        }
    }

    /**
     * Returns the user's friendship details (friend list, pending requests, incoming requests)
     * based on their username.
     */
    private FriendDetails getUserFriendshipData(String name, Database base) {
        try{for (FriendDetails data : base.MasterFriendData) {
            if (data.username.equals(name)) {
                return data;
            }
        }} catch (IllegalArgumentException excep) {
            throw new IllegalArgumentException("Could not find user"+name);
        }
    }

    public ArrayList<String> getFriendList() {
        Database base = loadDatabase();
        return getUserFriendshipData(this.currUser, base).friendlist;
    }

    public void sendFriendRequest(String username) {
        try {
            Database base = loadDatabase();
            FriendDetails sender = getUserFriendshipData(this.currUser, base);
            FriendDetails receiver = getUserFriendshipData(username, base);
            sender.pendingRequests.add(username);
            receiver.incomingRequests.add(this.currUser);
            updateDatabase(base);
        } catch (IllegalArgumentException excep) {
            throw new IllegalArgumentException("Could not find user"+username);
        }
    }

    /**
     * Returns the user object corresponding to a friend a given username.
     * Returns null if username not in friend list.
     */
    @Override
    public User getFriend(String username) {
        Database base = loadDatabase();
        FriendDetails data = getUserFriendshipData(this.currUser, base);
        for (String name : data.friendlist) {
            if (name.equals(username)) {
                return ... // TODO: sync using getting user from USER DAO to be implemented
            }
        }
        return null;
    }

    @Override
    public void addFriend(String username) {
        Database base = loadDatabase();
        FriendDetails u1 = getUserFriendshipData(this.currUser, base);
        u1.friendlist.add(username);
        FriendDetails u2 = getUserFriendshipData(username, base);
        u2.friendlist.add(this.currUser);
    }

    @Override
    public void removeFriend(String username) {

    }

    @Override
    public ArrayList<User> getPendingRequests() {
        return null;
    }

    @Override
    public ArrayList<User> getIncomingRequests() {
        return null;
    }

    @Override
    public void cancelPendingRequest(String username) {

    }

    @Override
    public void acceptIncomingRequest(String username) {

    }

    @Override
    public void rejectIncomingRequest(String username) {

    }

    @Override
    public FriendRequest getPendingRequest(String username) {
        return null;
    }

    @Override
    public FriendRequest getIncomingRequest(String username) {
        return null;
    }
}
