package interface_adapter;
import java.util.List;
import java.util.ArrayList;


public class ViewManagerModel {
    // Sets the default view to the signup page when application starts
    private ViewState state = ViewState.SIGNUP;
    private List<ViewManagerModelListener> listeners = new ArrayList<>();

    /**
     * Get current state
     * @return current view state
     */
    public ViewState getState () {
        return state;
    }

    /**
     * Updates current state
     * @param state new view state
     */
    public void setState (ViewState state) {
        this.state = state;
    }

    public void notifyViewChanged(){
        for (ViewManagerModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
    
}
