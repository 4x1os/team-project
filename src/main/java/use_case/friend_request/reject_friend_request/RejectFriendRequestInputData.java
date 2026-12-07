package use_case.friend_request.reject_friend_request;

/**
 * Input data created and passed onto interactor.
 * Contains data necessary to reject a specific incoming request.
 */
public class RejectFriendRequestInputData {
    private final String sender;

    /**
     * Creates new input data object.
     */
    public RejectFriendRequestInputData(String sender) {
        this.sender = sender;
    }

    /**
     * Returns sender's username as a string.
     */
    public String getSender() { return sender; }
}
