package interface_adapter;
import java.util.List;
import java.util.ArrayList;


public class ViewManagerModel {
    // Sets the default view to the signup page when application starts
    private String currentView = "";
    private List<ViewManagerModelListener> listeners = new ArrayList<>();

    /**
     * Get current state
     * @return current view state
     */
    public String getState () {
        return currentView;
    }

    /**
     * Updates current state
     * @param state new view state
     */
    public void setState (String currentView) {
        this.currentView = currentView;
    }

    public void addListener(ViewManagerModelListener listener) {
        listeners.add(listener);
    }


    public void notifyViewChanged(){
        for (ViewManagerModelListener listener : listeners) {
            listener.stateChanged();
        }
    }

}
