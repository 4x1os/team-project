package use_case.friend_request.accept_friend_request;

import data_access.FriendshipDataAccessObject;
import data_access.UserDataAccess;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;

/**
 * Use case interactor for when a user accepts a friend request.
 * Responsible for updating the database to reflect new changes
 * and communicating with the presenter.
 */
public class AcceptFriendRequestInteractor implements AcceptFriendRequestInputBoundary {
  private final AcceptFriendRequestDataInterface friendshipDAO;
  private final UserDataAccess userDataAccessObject;
  private final FriendRequestOutputBoundary outputBoundary;

  /**
   * Constructs the interactor.
   */
  public AcceptFriendRequestInteractor(
      FriendshipDataAccessObject friendshipDAO,
      UserDataAccess userDataAccessObject,
      FriendRequestOutputBoundary outputBoundary) {
    this.friendshipDAO = friendshipDAO;
    this.userDataAccessObject = userDataAccessObject;
    this.outputBoundary = outputBoundary;
  }

  /**
   * Executes logic for the use case.
   */
  @Override
  public void execute(AcceptFriendRequestInputData inputData) {
    String sender = inputData.getSender();
    FriendRequestOutputBoundary outputBoundary = this.outputBoundary;
    if (sender == null) {
      outputBoundary.prepareFailView("Recipient cannot be left blank");
    } else if (!this.userDataAccessObject.usernameExists(sender)) {
      outputBoundary.prepareFailView("Intended request does not exist");
    } else if (!this.friendshipDAO.incomingRequestExists(sender)) {
      outputBoundary.prepareFailView("You do not have an incoming from this user");
    } else {
      this.friendshipDAO.acceptIncomingRequest(sender);
      this.friendshipDAO.deleteIncomingRequest(sender);

      FriendRequestOutputData outputData =
              new FriendRequestOutputData(
              "Friend request successfully accepted",
                      this.friendshipDAO.getIncomingRequests(),
                      this.friendshipDAO.getPendingRequests()
             );
      outputBoundary.prepareSuccessView(outputData);
    }
  }
}
