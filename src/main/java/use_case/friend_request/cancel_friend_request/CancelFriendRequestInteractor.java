package use_case.friend_request.cancel_friend_request;

import app.CurrentUser;
import data.FileUserFriendshipsDataAccessObject;
import data.UserDataAccessObject;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;

public class CancelFriendRequestInteractor implements CancelFriendRequestInputBoundary {
    private FileUserFriendshipsDataAccessObject friendshipDAO;
    private UserDataAccessObject userDataAccessObject;
    private FriendRequestOutputBoundary outputBoundary;

    public CancelFriendRequestInteractor(
            FileUserFriendshipsDataAccessObject friendshipDAO,
            UserDataAccessObject userDataAccessObject,
            FriendRequestOutputBoundary outputBoundary) {
        this.friendshipDAO = friendshipDAO;
        this.userDataAccessObject = userDataAccessObject;
        this.outputBoundary = outputBoundary;
    }

    public void execute(
            CurrentUser currentUser,
            CancelFriendRequestInputData inputData) {
        String recipient = inputData.getRecipient();
        UserDataAccessObject data = this.userDataAccessObject;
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
