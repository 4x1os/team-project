package interface_adapter.dashboard;

import entity.Prediction;

import java.util.ArrayList;
import java.util.List;

public class DashboardState {
    private List<Prediction> list = new ArrayList<Prediction>();

    public List<Prediction> getPredictions() { return list; }

    public void setPredictions(List<Prediction> list) { this.list = list; }
}
