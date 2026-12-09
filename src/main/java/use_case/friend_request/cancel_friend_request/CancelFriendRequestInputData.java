package use_case.friend_request.cancel_friend_request;

/**
 * Input data created and passed onto interactor.
 * Contains data necessary to cancel pending friend request to a recipient.
 */
public class CancelFriendRequestInputData {
    private final String currentUser;
    private final String recipient;

    /**
     * Constructs a new instance of the input data.
     */
    public CancelFriendRequestInputData(String currentUser, String recipient) {
        this.currentUser = currentUser;
        this.recipient = recipient;
    }

    /**
     * Returns intended recipient of the request.
     */
    public String getRecipient() { return recipient; }
}
