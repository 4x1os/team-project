package data;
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

public class FileUserFriendshipsDataAccessObject implements
        SendFriendRequestDataInterface,
        CancelFriendRequestDataInterface,
        AcceptFriendRequestDataInterface,
        RejectFriendRequestDataInterface,
        FriendListDataInterface {
    private String currUser;
    private final Gson gson;
    private final Path dataFilePath;
    private final UserDataAccessObject userdataDAO;

    public FileUserFriendshipsDataAccessObject(
            String username, String filename, UserDataAccessObject data
    ) {
        this.currUser = username;
        this.gson = new GsonBuilder().create();
        this.dataFilePath = Paths.get(filename);
        this.userdataDAO = data;
        createFile();
    }
    public void setCurrUser(String u) {
        this.currUser = u;
    }

    @Override
    public void sendRequest(String recipient) {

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
        try (Writer writer = Files.newBufferedWriter(dataFilePath)) {
            gson.toJson(base, writer); // i love you gson <3
        } catch (IOException excep) {
            throw new RuntimeException("Could not update database", excep);
        }
    }

    /**
     * Return database containing all the persistent friendship memory.
     * Loaded at the beginning of each user session.
     */
    private Database loadDatabase() {
        try (Reader reader = Files.newBufferedReader(dataFilePath)) {
            Database base = gson.fromJson(reader, Database.class);
            if (base == null) {
                return new Database();
            } else {
                return base;
            }
        } catch (IOException excep) {
            throw new RuntimeException("Could not load database", excep);
        }
    }

    /**
     * Returns the user's friendship details (friend list, pending requests, incoming requests)
     * based on their username.
     */
    private FriendDetails getUserFriendshipData(String name, Database base) {
        for (FriendDetails data : base.MasterFriendData) {
                if (data.username.equals(name)) {
                    return data;
                }
            }
        throw new IllegalArgumentException("Could not find user" + name);
        }

    public boolean checkUserExists(String name) {
        Database base = loadDatabase();
        for (FriendDetails u : base.MasterFriendData) {
            if (u.username.equals(name)) {
                return true;
            }
        } return false;
    }

    public void addNewUser(String name) {
        Database base = loadDatabase();
        if (!checkUserExists(name)) {
            FriendDetails newUser = new FriendDetails(name);
            base.MasterFriendData.add(newUser);
            updateDatabase(base);
        }
    }

    public ArrayList<User> getFriendList() {
        Database base = loadDatabase();
        ArrayList<String> list = getUserFriendshipData(this.currUser, base).friendlist;
        ArrayList<User> retlist = new ArrayList<>();
        for (String s : list) {
            retlist.add(this.userdataDAO.getUser(s));
        }
        return retlist;
    }

    public boolean friendExists(String name) {
        Database base = loadDatabase();
        ArrayList<String> list = getUserFriendshipData(this.currUser, base).friendlist;
        return list.contains(name);
    }

    public ArrayList<User> getIncomingRequests() {
        Database base = loadDatabase();
        ArrayList<String> list = getUserFriendshipData(this.currUser, base).incomingRequests;
        ArrayList<User> retlist = new ArrayList<>();
        for (String s : list) {
            retlist.add(this.userdataDAO.getUser(s));
        }
        return retlist;
    }

    public Boolean incomingRequestExists(String sender) {
        Database base = loadDatabase();
        ArrayList<String> incomingRequests = getUserFriendshipData(this.currUser, base).incomingRequests;
        for (String incomingRequest : incomingRequests) {
            if (incomingRequest.equals(sender)) {
                break;
            }
        }
        ArrayList<String> pendingRequests = getUserFriendshipData(sender, base).pendingRequests;
        for (String pendingRequest : pendingRequests) {
            if (pendingRequest.equals(this.currUser)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<User> getPendingRequests() {
        Database base = loadDatabase();
        ArrayList<String> list = getUserFriendshipData(this.currUser, base).pendingRequests;
        ArrayList<User> retlist = new ArrayList<>();
        for (String s : list) {
            retlist.add(this.userdataDAO.getUser(s));
        }
        return retlist;
    }

    public Boolean pendingRequestExists(String recipient) {
        Database base = loadDatabase();
        ArrayList<String> pendingRequests = getUserFriendshipData(this.currUser, base).pendingRequests;
        for (String pendingRequest : pendingRequests) {
            if (pendingRequest.equals(recipient)) {
                break;
            }
        }
        ArrayList<String> incomingRequests = getUserFriendshipData(recipient, base).incomingRequests;
        for (String incomingRequest : incomingRequests) {
            if (incomingRequest.equals(this.currUser)) {
                return true;
            }
        }
        return false;
    }

    public void createRequest(String recipient) {
        Database base = loadDatabase();
        ArrayList<String> pendingRequests = getUserFriendshipData(this.currUser, base).pendingRequests;
        pendingRequests.add(recipient);
        ArrayList<String> userIncomingRequests = getUserFriendshipData(recipient, base).incomingRequests;
        userIncomingRequests.add(this.currUser);
        updateDatabase(base);
    }

    public void deletePendingRequest(String recipient) {
        Database base = loadDatabase();
        ArrayList<String> pendingRequests = getUserFriendshipData(this.currUser, base).pendingRequests;
        for (int i = 0; i < pendingRequests.size(); i++) {
            if (pendingRequests.get(i).equals(recipient)) {
                pendingRequests.remove(i);
                break;
            }
        }
        ArrayList<String> userIncomingRequests = getUserFriendshipData(recipient, base).incomingRequests;
        for (int i = 0; i < userIncomingRequests.size(); i++) {
            if (userIncomingRequests.get(i).equals(this.currUser)) {
                userIncomingRequests.remove(i);
                break;
            }
        }
        updateDatabase(base);
    }

    public void deleteIncomingRequest(String sender) {
        Database base = loadDatabase();
        ArrayList<String> pendingRequests = getUserFriendshipData(sender, base).pendingRequests;
        for (int i = 0; i < pendingRequests.size(); i++) {
            if (pendingRequests.get(i).equals(this.currUser)) {
                pendingRequests.remove(i);
                break;
            }
        }
        ArrayList<String> userIncomingRequests = getUserFriendshipData(this.currUser, base).incomingRequests;
        for (int i = 0; i < userIncomingRequests.size(); i++) {
            if (userIncomingRequests.get(i).equals(sender)) {
                userIncomingRequests.remove(i);
                break;
            }
        }
        updateDatabase(base);
    }

    public void addFriend(String name) {
        Database base = loadDatabase();
        this.getUserFriendshipData(name, base).friendlist.add(this.currUser);
        this.getUserFriendshipData(this.currUser, base).friendlist.add(name);
        updateDatabase(base);
    }

}