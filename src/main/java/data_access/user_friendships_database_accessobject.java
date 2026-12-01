package data_access;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import entity.FriendRequest;
import entity.User;
import entity.UserFactory;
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
// TODO: test, impleementations fo getUser are placeholders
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
        FileUserDataAccessObject perturbed = new FileUserDataAccessObject("data/userdata_fake.csv", new UserFactory());
        FriendDetails data = getUserFriendshipData(this.currUser, base);
        for (String name : data.friendlist) {
            if (name.equals(username)) {
                return perturbed.getUser(username); // TODO: sync using getting user from USER DAO to be implemented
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
        Database base = loadDatabase();
        try {
            FriendDetails u1 = getUserFriendshipData(this.currUser, base);
            for (int i = 0; i < u1.friendlist.size(); i++) {
                if (u1.friendlist.get(i).equals(username)) {
                    u1.friendlist.remove(i);
                    break;
                }
            }
            FriendDetails u2 = getUserFriendshipData(username, base);
            for (int i = 0; i < u2.friendlist.size(); i++) {
                if (u2.friendlist.get(i).equals(this.currUser)) {
                    u2.friendlist.remove(i);
                    break;
                }
            }
        } catch (IllegalArgumentException excep) {
            throw new IllegalArgumentException("Cannot find this friend"+username);
        }
    }

    @Override
    public ArrayList<User> getPendingRequests() {
        Database base = loadDatabase();
        FileUserDataAccessObject perturbed = new FileUserDataAccessObject("data/userdata_fake.csv", new UserFactory());
        ArrayList<String> pendingList = getUserFriendshipData(this.currUser, base).pendingRequests;
        ArrayList<User> retList = new ArrayList<User>();
        for (String s : pendingList) {
            retList.add(perturbed.getUser(s));
        }
        return retList;
    }

    @Override
    public ArrayList<User> getIncomingRequests() {
        Database base = loadDatabase();
        FileUserDataAccessObject perturbed = new FileUserDataAccessObject("data/userdata_fake.csv", new UserFactory());
        ArrayList<String> incomingList = getUserFriendshipData(this.currUser, base).incomingRequests;
        ArrayList<User> retList = new ArrayList<User>();
        for (String s : incomingList) {
            retList.add(perturbed.getUser(s));
        }
        return retList;
    }

    @Override
    public void cancelPendingRequest(String username) {
        Database base = loadDatabase();
        ArrayList<String> pendingList = getUserFriendshipData(this.currUser, base).pendingRequests;
        for (int i = 0; i < pendingList.size(); i++) {
            if (pendingList.get(i).equals(username)) {
                pendingList.remove(i);
                break;
            }
        }
        ArrayList<String> incomingList = getUserFriendshipData(username, base).incomingRequests;
        for (int i = 0; i < incomingList.size(); i++) {
            if (incomingList.get(i).equals(this.currUser)) {
                incomingList.remove(i);
                return;
            }
        }
    }

    @Override
    public void acceptIncomingRequest(String username) { // TODO: there has to be a better way to implement this bruh
        // remove friend request
        Database base = loadDatabase();
        FriendDetails u1 = getUserFriendshipData(this.currUser, base);
        for (int i = 0; i < u1.pendingRequests.size(); i++) {
            if (u1.pendingRequests.get(i).equals(username)) {
                u1.pendingRequests.remove(i);
                break;
            }
        }
        FriendDetails u2 = getUserFriendshipData(username, base);
        for (int i = 0; i < u2.incomingRequests.size(); i++) {
            if (u2.incomingRequests.get(i).equals(this.currUser)) {
                u2.incomingRequests.remove(i);
                return;
            }
        }
        // update friend list
        u1.friendlist.add(username);
        u2.friendlist.add(this.currUser);
    }

    @Override
    public void rejectIncomingRequest(String username) {  // TODO: ts is the same body :(
        Database base = loadDatabase();
        ArrayList<String> incomingList = getUserFriendshipData(this.currUser, base).incomingRequests;
        for (int i = 0; i < incomingList.size(); i++) {
            if (incomingList.get(i).equals(username)) {
                incomingList.remove(i);
                break;
            }
        }
        ArrayList<String> pendingRequests = getUserFriendshipData(username, base).pendingRequests;
        for (int i = 0; i < pendingRequests.size(); i++) {
            if (pendingRequests.get(i).equals(this.currUser)) {
                pendingRequests.remove(i);
                return;
            }
        }
    }
    @Override // TODO: work in progress - need to update User DAO
    public FriendRequest getPendingRequest(String username) {
//        Database base = loadDatabase();
//        FriendDetails u1 = getUserFriendshipData(this.currUser, base);
        return null;
    }

    @Override // TODO: work in progress - need to update User DAO
    public FriendRequest getIncomingRequest(String username) {
        return null;
    }
}
