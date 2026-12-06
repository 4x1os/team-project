package use_case.friend_request.search_all_users;

import java.util.concurrent.ExecutionException;

public interface SearchAllUsersInputBoundary {
    void execute(SearchAllUsersInputData input) throws ExecutionException, InterruptedException;
}
