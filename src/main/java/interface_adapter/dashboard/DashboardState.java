package interface_adapter.dashboard;

import entity.Prediction;

import java.util.ArrayList;
import java.util.List;

public class DashboardState {
    private String username = "";

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    private List<Prediction> list = new ArrayList<Prediction>();

    private String fetchError = "";

    public List<Prediction> getPredictions() { return list; }

    public void setPredictions(List<Prediction> list) { this.list = list; }

    public String getFetchError() { return this.fetchError; }

    public void setFetchError(String error) { this.fetchError = error; }
}
