package view;

import entity.Prediction;
import entity.PredictionOption;
import interface_adapter.ViewManagerModel;
import interface_adapter.create_prediction.CreatePredictionViewModel;
import interface_adapter.dashboard.DashboardController;
import interface_adapter.dashboard.DashboardState;
import interface_adapter.dashboard.DashboardViewModel;
import interface_adapter.dashboard.DashboardViewModelListener;
import interface_adapter.friend_system.FriendListViewModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class DashboardView extends JPanel implements ActionListener, DashboardViewModelListener {

    private final DashboardViewModel dashboardViewModel;
    private final ViewManagerModel viewManagerModel;
    private final JPanel board = new JPanel();
    private final JPanel field = new JPanel();
    private DashboardController controller = null;
    private final JButton move;
    private final JButton refresh;
    private final JButton goToFriendList;

    public DashboardView(DashboardViewModel dashboardViewModel, ViewManagerModel viewManagerModel){
        this.dashboardViewModel = dashboardViewModel;
        this.dashboardViewModel.addListener(this);
        this.viewManagerModel = viewManagerModel;

        final JLabel title = new JLabel("Dashboard");

        move = new JButton("create prediction");

        refresh = new JButton("refresh");
        goToFriendList = new JButton("Friend List");


        move.addActionListener(e ->{
            this.viewManagerModel.setState(CreatePredictionViewModel.VIEW_NAME);
            this.viewManagerModel.notifyViewChanged();
        });

        refresh.addActionListener(e ->{
            controller.execute();
            System.out.println("clicked refresh");
        });

        goToFriendList.addActionListener(e -> {
            this.viewManagerModel.setState(FriendListViewModel.VIEW_NAME);
            this.viewManagerModel.notifyViewChanged();
        });

        board.add(title);
        board.add(move);
        board.add(refresh);
        board.add(field);

        this.add(board);
    }

    @Override
    public void stateChanged(){
        setFields(dashboardViewModel.getState());
    }

    private void setFields(DashboardState state){
        field.removeAll();
        field.setLayout(new BoxLayout(field, BoxLayout.Y_AXIS));
        for (Prediction p : state.getPredictions()){
            System.out.println("theres a prediction");
            JPanel prediction = new JPanel();
            prediction.setLayout(new BoxLayout(prediction, BoxLayout.Y_AXIS));
            JLabel title = new JLabel(p.getTitle());
            JLabel description = new JLabel(p.getDescription());
            List<PredictionOption> options = p.getOptions();
            JButton option1 = new JButton(options.get(0).getText());
            JButton option2 = new JButton(options.get(1).getText());
            prediction.add(title);
            prediction.add(description);
            prediction.add(option1);
            prediction.add(option2);
            field.add(prediction);
        }
        field.repaint();
        field.revalidate();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Click: " + e);
    }

    public void setDashboardController(DashboardController controller) { this.controller = controller; }
}
