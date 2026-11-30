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

// TODO: fix the style of the file name. i think something has to be capitalised idk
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
    private static class FriendDetails {
        String username;
        ArrayList<String> friendlist = new ArrayList<>();
        ArrayList<String> pendingRequests = new ArrayList<>();
        ArrayList<String> incomingRequests = new ArrayList<>();

        FriendDetails(String username) {
            this.username = username;
        }
    }
    private static class Database {
        ArrayList<FriendDetails> MasterFriendData = new ArrayList<>();
    }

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
    private void updateDatabase(Database base) {
        try (Writer writer = Files.newBufferedWriter(dataFilePath)){
            gson.toJson(base,writer);
        }catch (IOException excep) {
            throw new RuntimeException("Could not update database", excep);
        }
    }
    private Database loadDatabase() {
        try (Reader reader = Files.newBufferedReader(dataFilePath)){
            Database base = gson.fromJson(reader, Database.class);
            if (base == null) {return new Database();}
            else { return base; }
        } catch (IOException excep) {
            throw new RuntimeException("Could not load database", excep);
        }
    }
    private FriendDetails getUserFriendshipData(String name, Database base) {
        for (FriendDetails data : base.MasterFriendData) {
            if (data.username.equals(name)) {
                return data;
            }
        }
        // does not exist, make new empty FriendDetails for username
        FriendDetails data = new FriendDetails(name);
        base.MasterFriendData.add(data);
        return data;
    }

    @Override
    public User getFriend(String username) {
        return null;
    }

    @Override
    public void addFriend(String username) {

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
