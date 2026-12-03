package use_case.friend_list;

/**
 * Defines what the interactor can do to input data.
 */
public interface FriendListInputBoundary {
    void execute(FriendListInputData input);

    void switchToRequestView();
}
