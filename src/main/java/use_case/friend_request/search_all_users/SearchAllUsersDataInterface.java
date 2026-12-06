package use_case.friend_request.search_all_users;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

public interface SearchAllUsersDataInterface {
    ArrayList<String> getAllUsernames() throws InterruptedException, ExecutionException;
}
