package interface_adapter.friend_system;

import use_case.friend_request.search_all_users.SearchAllUsersInputBoundary;
import use_case.friend_request.search_all_users.SearchAllUsersInputData;


public class SearchAllUsersController {
    private final SearchAllUsersInputBoundary interactor;

    public SearchAllUsersController(SearchAllUsersInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute() {
        System.out.println("reached search all users controller");
        interactor.execute(new SearchAllUsersInputData());
    }
}