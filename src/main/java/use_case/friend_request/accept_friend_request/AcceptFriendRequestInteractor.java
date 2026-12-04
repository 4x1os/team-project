package use_case.friend_request.accept_friend_request;

public class AcceptFriendRequestInteractor implements AcceptFriendRequestInputBoundary {

    @Override
    public void execute(AcceptFriendRequestInputData inputData) {
        inputData.getCurrentUser();

    }
}
