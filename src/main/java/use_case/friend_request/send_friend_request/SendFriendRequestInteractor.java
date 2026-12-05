package use_case.friend_request.send_friend_request;
import app.CurrentUser;
import data.FriendshipDataAccessObject;
import data.UserDataAccessObject;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;

public class SendFriendRequestInteractor implements SendFriendRequestInputBoundary{
    private FriendshipDataAccessObject friendshipDAO;
    private UserDataAccessObject userDataAccessObject;
    private FriendRequestOutputBoundary outputBoundary;

    public SendFriendRequestInteractor(
            FriendshipDataAccessObject friendshipDAO,
            UserDataAccessObject userDataAccessObject,
            FriendRequestOutputBoundary outputBoundary) {
        this.friendshipDAO = friendshipDAO;
        this.userDataAccessObject = userDataAccessObject;
        this.outputBoundary = outputBoundary;
    }

    @Override
    public void execute(CurrentUser currentUser, SendFriendRequestInputData inputData) {
        String recipient = inputData.getRecipient();
        UserDataAccessObject data = this.userDataAccessObject;
        if (recipient == null) {
            outputBoundary.prepareFailView("Recipient cannot be left blank");
        } else if (!data.usernameExists(recipient)) {
            outputBoundary.prepareFailView("Intended recipient does not exist");
        } else if (this.friendshipDAO.friendExists(recipient)) {
            outputBoundary.prepareFailView("User is already a friend");
        } else if (recipient.equals(currentUser.getUsername())) {
            outputBoundary.prepareFailView("You cannot send a request to yourself");
        } else if (this.friendshipDAO.pendingRequestExists(recipient)) {
            outputBoundary.prepareFailView("You already have a pending request to this user");
        } else if (this.friendshipDAO.incomingRequestExists(recipient)) {
            outputBoundary.prepareFailView("You already have an incoming request from this user");
        } else {
            this.friendshipDAO.createRequest(recipient);
            String message = "Friend request successfully sent";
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
