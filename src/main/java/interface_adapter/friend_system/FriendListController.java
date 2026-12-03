package interface_adapter.friend_system;

import use_case.friend_list.FriendListInputBoundary;
import use_case.friend_list.FriendListInputData;

public class FriendListController {
    private final FriendListInputBoundary inputBoundary; // for the sake oc clean architeucr

    public FriendListController(FriendListInputBoundary inputBoundary) {
        this.inputBoundary = inputBoundary;
    }

    public void execute() {
        FriendListInputData inputData = new FriendListInputData(); // for clean archietecture, doesnt acc get caleld
        inputBoundary.execute(inputData);
    }

    public void switchToRequestView() { inputBoundary.switchToRequestView(); }

}
