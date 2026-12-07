package use_case.friend_request.accept_friend_request;

import entity.User;
import java.util.ArrayList;

/**
 * Controls dependencies between friendship database and use case interactor.
 */
public interface AcceptFriendRequestDataInterface {
  /**
   * Checks if an incoming request from sender exists in the database.
   */
  Boolean incomingRequestExists(String sender);

  /**
   * Deletes record of an incoming request from the sender in the database.
   */
  void deleteIncomingRequest(String sender);

  /**
   * Updates data to reflect accepting an incoming request from the sender
   * with username name.
   */
  void acceptIncomingRequest(String name);

  /**
   * Returns a user's incoming friend requests.
   */
  ArrayList<User> getIncomingRequests();

  /**
   * Returns a user's pending friend requests.
   */
  ArrayList<User> getPendingRequests();
}
