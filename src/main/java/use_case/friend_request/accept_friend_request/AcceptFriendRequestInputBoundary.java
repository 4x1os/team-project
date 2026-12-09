package use_case.friend_request.accept_friend_request;

/**
 * Controls dependencies between controller and use case interactor.
 */
public interface AcceptFriendRequestInputBoundary {
  /**
   * Execute the use case.
   */
  void execute(AcceptFriendRequestInputData inputData);
}
