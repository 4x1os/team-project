package interface_adapter.friend_system;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestOutputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestOutputBoundary;
import use_case.friend_request.reject_friend_request.RejectFriendRequestOutputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestOutputBoundary;

public class FriendRequestPresenter implements
        AcceptFriendRequestOutputBoundary,
        CancelFriendRequestOutputBoundary,
        RejectFriendRequestOutputBoundary,
        SendFriendRequestOutputBoundary
        {
    private final FriendRequestViewModel fRvm;

    public FriendRequestPresenter(FriendRequestViewModel vm) {
        this.fRvm = vm;
    }

    @Override
    public void prepareSuccessView() {
    }

}
