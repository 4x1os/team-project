package use_case.friend_request.reject_friend_request;

import app.CurrentUser;
import data.FileUserFriendshipsDataAccessObject;
import data.UserDataAccessObject;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;

public class RejectFriendRequestInteractor implements RejectFriendRequestInputBoundary {
    private final FileUserFriendshipsDataAccessObject friendshipDAO;
    private final UserDataAccessObject userDataAccessObject;
    private FriendRequestOutputBoundary outputBoundary;

    public RejectFriendRequestInteractor(
            FileUserFriendshipsDataAccessObject friendshipDAO,
            UserDataAccessObject userDataAccessObject,
            FriendRequestOutputBoundary outputBoundary) {
        this.friendshipDAO = friendshipDAO;
        this.userDataAccessObject = userDataAccessObject;
        this.outputBoundary = outputBoundary;
    }

    public void execute(CurrentUser user, RejectFriendRequestInputData inputData) {
        String sender = inputData.getSender();
        UserDataAccessObject data = this.userDataAccessObject;
        FriendRequestOutputBoundary outputBoundary = this.outputBoundary;
        if (sender == null) {
            outputBoundary.prepareFailView("Recipient cannot be left blank");
        } else if (!data.usernameExists(sender)) {
            outputBoundary.prepareFailView("Intended request does not exist");
        } else if (!this.friendshipDAO.incomingRequestExists(sender)) {
            outputBoundary.prepareFailView("You do not have an incoming from this user");
        } else {
            this.friendshipDAO.deleteIncomingRequest(sender);

            String message = "Friend request successfully rejected";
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
