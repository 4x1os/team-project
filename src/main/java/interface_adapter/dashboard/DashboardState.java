package interface_adapter.dashboard;

import entity.Prediction;

import java.util.ArrayList;
import java.util.List;

public class DashboardState {
    private String username = "";
    private int tBucks;

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public int getTBucks() { return tBucks;}

    public void setTBucks(int tBucks) { this.tBucks = tBucks;}

    private List<Prediction> list = new ArrayList<Prediction>();

    public List<Prediction> getPredictions() { return list; }

    public void setPredictions(List<Prediction> list) { this.list = list; }
}
