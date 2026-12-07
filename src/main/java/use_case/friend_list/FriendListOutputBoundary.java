package use_case.friend_list;

/**
 * Determines what the presenter is allowed to do with the output data.
 */
public interface FriendListOutputBoundary {
    /**
     * Prepare the success view for when the use case successfully executes.
     */
    void prepareSuccessView(FriendListOutputData outputData);

    /**
     * Switches to the friend request view from the list view.
     */
    void switchToRequestView();
}
