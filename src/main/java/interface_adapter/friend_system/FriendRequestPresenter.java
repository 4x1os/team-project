package interface_adapter.friend_system;
import use_case.friend_request.FriendRequestOutputBoundary;
import use_case.friend_request.FriendRequestOutputData;

public class FriendRequestPresenter implements FriendRequestOutputBoundary {
    private final FriendRequestViewModel fRvm;

    public FriendRequestPresenter(FriendRequestViewModel vm) {
        this.fRvm = vm;
    }
    @Override
    public void prepareSuccessView(FriendRequestOutputData outputData) {
        fRvm.getIncomingRequests();
        fRvm.getOutgoingRequests();
        fRvm.firePropertyChanged();
    }
}
