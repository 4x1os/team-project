package use_case.friend_list;

/**
 * Defines what the interactor can do to input data.
 */
public interface FriendListInputBoundary {

    /**
     * Executes the use case.
     */
    void execute(FriendListInputData input);
}
