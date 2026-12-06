package use_case.friend_request.search_all_users;
import data.UserDataAccessObject;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

public class SearchAllUsersInteractor implements SearchAllUsersInputBoundary {
    private final UserDataAccessObject userDAO;
    private final SearchAllUsersOutputBoundary outputBoundary;

    public SearchAllUsersInteractor(
            UserDataAccessObject userDAO,
            SearchAllUsersOutputBoundary outputBoundary
    ) {
        this.userDAO = userDAO;
        this.outputBoundary = outputBoundary;
    }

    public void execute(SearchAllUsersInputData input) throws ExecutionException, InterruptedException {
        ArrayList<String> usernames = this.userDAO.getAllUsernames();
        SearchAllUsersOutputData outputData = new SearchAllUsersOutputData(usernames);
        if (outputData != null) {
            this.outputBoundary.prepareSuccessView(outputData);
        } else {
            this.outputBoundary.prepareFailView("Could not create list");
        }
    }
}
