package use_case.friend_request.reject_friend_request;

import data_access.FriendshipDataAccessObject;
import data_access.UserDataAccess;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;
import use_case.session.Session;

public class RejectFriendRequestInteractor implements RejectFriendRequestInputBoundary {
    private final FriendshipDataAccessObject friendshipDAO;
    private final UserDataAccess userDataAccessObject;
    private FriendRequestOutputBoundary outputBoundary;
    private Session session;

    public RejectFriendRequestInteractor(
            FriendshipDataAccessObject friendshipDAO,
            UserDataAccess userDataAccessObject,
            FriendRequestOutputBoundary outputBoundary,
            Session session) {
        this.friendshipDAO = friendshipDAO;
        this.userDataAccessObject = userDataAccessObject;
        this.outputBoundary = outputBoundary;
        this.session = session;
    }

    public void execute(RejectFriendRequestInputData inputData) {
        String sender = inputData.getSender();
        UserDataAccess data = this.userDataAccessObject;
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
