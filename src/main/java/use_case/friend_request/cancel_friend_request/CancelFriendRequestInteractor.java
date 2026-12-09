package use_case.friend_request.cancel_friend_request;

import data_access.FriendshipDataAccessObject;
import data_access.UserDataAccess;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;

/**
 * Executes logic for cancelling a pending request.
 */
public class CancelFriendRequestInteractor implements CancelFriendRequestInputBoundary {
    private FriendshipDataAccessObject friendshipDAO;
    private UserDataAccess userDataAccessObject;
    private FriendRequestOutputBoundary outputBoundary;

    public CancelFriendRequestInteractor(
            FriendshipDataAccessObject friendshipDAO,
            UserDataAccess userDataAccessObject,
            FriendRequestOutputBoundary outputBoundary) {
        this.friendshipDAO = friendshipDAO;
        this.userDataAccessObject = userDataAccessObject;
        this.outputBoundary = outputBoundary;
    }

    /**
     * Executes use case.
     * Confirms validity of cancel request and updates database to match.
     */
    public void execute(
            CurrentUser currentUser,
            CancelFriendRequestInputData inputData) {
    public void execute(CancelFriendRequestInputData inputData) {
        String recipient = inputData.getRecipient();
        UserDataAccess data = this.userDataAccessObject;
        if (recipient == null) {
            outputBoundary.prepareFailView("Recipient cannot be left blank");
        } else if (!data.usernameExists(recipient)) {
            outputBoundary.prepareFailView("Intended request does not exist");
        } else if (!this.friendshipDAO.pendingRequestExists(recipient)) {
            outputBoundary.prepareFailView("You do not have a pending request to this user");
        } else {
            this.friendshipDAO.deletePendingRequest(recipient);
            String message = "Friend request successfully cancelled";
            FriendRequestOutputData outputData =
                    new FriendRequestOutputData(
                            message,
                            this.friendshipDAO.getIncomingRequests(),
                            this.friendshipDAO.getPendingRequests()
                    );
            outputBoundary.prepareSuccessView(outputData);
        }
    }
}
