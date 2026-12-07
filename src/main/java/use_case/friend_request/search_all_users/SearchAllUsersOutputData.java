package use_case.friend_request.search_all_users;
import java.util.ArrayList;

public class SearchAllUsersOutputData {
    private final ArrayList<String> allUsers;

    public SearchAllUsersOutputData(ArrayList<String> allUsers) {
        this.allUsers = allUsers;
    }

    public ArrayList<String> getAllUsers() { return this.allUsers; }
}
