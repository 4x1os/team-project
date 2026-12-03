package use_case.friend_request;

/**
 * Information needed for managing friend request use case.
 */
public class FriendRequestInputData {
    private final String requestRecipient;
    private final String requestSender;
    private final String action;

    public FriendRequestInputData(String requestRecipient, String requestSender, String action) {
        this.requestRecipient = requestRecipient;
        this.requestSender = requestSender;
        this.action = action;
    }
}