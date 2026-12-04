package use_case.friend_request.send_friend_request;
import data.FileUserFriendshipsDataAccessObject;

public class SendFriendRequestInteractor implements SendFriendRequestInputBoundary{
    @Override
    public void execute(SendFriendRequestInputData inputData) {
        String recipient = inputData.getRecipient();
        // get user from recipient somehow

    }
}
