package use_case.friend_request.accept_friend_request;

/**
 * Input data created by controller to pass into use case interactor.
 * Created when user accepts friend request in the view to trigger logic execution.
 */
public class AcceptFriendRequestInputData {
  private final String currentUser;
  private final String sender;

  /**
   * Initialise an instance of the input data to pass onto use case interactor.
   */
  public AcceptFriendRequestInputData(String currentUser, String sender) {
    this.currentUser = currentUser;
    this.sender = sender;
  }

  /**
   * Returns the username of the current user.
   */
  public String getCurrentUser() {
    return currentUser;
  }

  /**
   * Returns the username of the new friend.
   */
  public String getSender() {
    return sender;
  }
}

