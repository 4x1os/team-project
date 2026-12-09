package use_case.friend_request.search_all_users;
import data_access.UserDataAccess;
import use_case.FriendshipDataAccessInterface;

import java.util.ArrayList;

public class SearchAllUsersInteractor implements SearchAllUsersInputBoundary {
    private final UserDataAccess userDAO;
    private final SearchAllUsersOutputBoundary outputBoundary;

    public SearchAllUsersInteractor(
            UserDataAccess userDAO,
            SearchAllUsersOutputBoundary outputBoundary
    ) {
        this.userDAO = userDAO;
        this.outputBoundary = outputBoundary;
    }

    public void execute(SearchAllUsersInputData input) {
        System.out.println("interactor called");
        ArrayList<String> usernames = this.userDAO.getAllUsernames();
        SearchAllUsersOutputData outputData = new SearchAllUsersOutputData(usernames);
        this.outputBoundary.prepareSuccessView(outputData);
    }
}
