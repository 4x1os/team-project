package view;


import interface_adapter.ViewManagerModel;
import interface_adapter.dashboard.*;
import interface_adapter.friend_system.FriendListController;
import interface_adapter.friend_system.FriendListViewModel;
import interface_adapter.login.LoginViewModel;
import use_case.friend_list.FriendListInputBoundary;
import use_case.friend_list.FriendListInputData;
import use_case.friend_list.FriendListInteractor;
import interface_adapter.signup.SignupState;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class DashboardView extends JPanel implements ActionListener, DashboardViewModelListener {

    private final DashboardViewModel dashboardViewModel;
    private final ViewManagerModel viewManagerModel;
    private final JPanel board = new JPanel();
    private final JLabel greetings = new JLabel();
    private final JLabel tBucksLabel = new JLabel("tBucks: ");
    private final JPanel field = new JPanel();
    private VotePredictionController voteController;
    private boolean voting;
    private DashboardController controller = null;
    private DeletePredictionController deleteController = null;
    private final JButton goToFriendList;
    private final JButton addPrediction;
    private final JButton refreshPredictions;
    private final JButton logout;
    private final JScrollPane scrollFrame = new JScrollPane(field);
    private FriendListController friendListController;

    public DashboardView(DashboardViewModel dashboardViewModel, ViewManagerModel viewManagerModel){
        this.dashboardViewModel = dashboardViewModel;
        this.dashboardViewModel.addListener(this);
        this.viewManagerModel = viewManagerModel;

        final JLabel title = new JLabel(DashboardViewModel.DASHBOARD_TITLE);

        addPrediction = new JButton("Create prediction");

        refreshPredictions = new JButton("Refresh");
        goToFriendList = new JButton("Friend List");
        logout = new JButton("Logout");

        addPrediction.addActionListener(e ->{
            controller.switchToCreatePredictionView();
        });

        refreshPredictions.addActionListener(e ->{
            controller.execute();
        });

        goToFriendList.addActionListener(e -> {
            friendListController.execute();

            this.viewManagerModel.setState(FriendListViewModel.VIEW_NAME);
            this.viewManagerModel.notifyViewChanged();
        });

        logout.addActionListener(e ->{
            controller.switchToLoginView();
        });

        field.setAutoscrolls(true);
        field.setMaximumSize(new Dimension(500,10000));
        scrollFrame.setPreferredSize(new Dimension(500,1000));

        //board.add(title);
        //board.add(addPrediction);
        //board.add(refreshPredictions);
        //board.add(logout);


        board.setLayout(new BorderLayout());

        // Put's all of interative buttons together
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.add(title);
        buttonsPanel.add(addPrediction);
        buttonsPanel.add(refreshPredictions);
        board.add(goToFriendList);
        buttonsPanel.add(logout);

        //Put all profile information together
        JPanel profilePanel = new JPanel();
        profilePanel.setLayout(new BoxLayout(profilePanel, BoxLayout.Y_AXIS));
        profilePanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 10));

        greetings.setAlignmentX(Component.LEFT_ALIGNMENT);
        tBucksLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        profilePanel.add(greetings);
        profilePanel.add(tBucksLabel);

        board.add(profilePanel, BorderLayout.WEST);
        board.add(buttonsPanel, BorderLayout.EAST);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.add(board);
        this.add(scrollFrame);

    }

    @Override
    public void stateChanged(){
        final DashboardState currentState = dashboardViewModel.getState();
        greetings.setText("Hi, " + currentState.getUsername());
        tBucksLabel.setText("<html><b>tBucks:</b> <span style='font-weight: normal;'>"
                + currentState.getTBucks() + "</span></html>");
        if (!Objects.equals(currentState.getFetchError(), "")) {
            JOptionPane.showMessageDialog(this, currentState.getFetchError());
            currentState.setFetchError("");
        }

        setFields(currentState);
    }

    private void setFields(DashboardState state){
        field.removeAll();
        field.setLayout(new BoxLayout(field, BoxLayout.Y_AXIS));

        List<String> titles = state.getTitles();
        List<String> descriptions = state.getDescriptions();
        List<List<String>> optionTitles = state.getOptionTitles();
        List<List<Integer>> optionVotes = state.getOptionVoteCounts();
        List<String> authors = state.getAuthors();



        for (int i = 0; i<titles.toArray().length; i++){
            JPanel prediction = new JPanel();
            prediction.setLayout(new BoxLayout(prediction, BoxLayout.Y_AXIS));
            JLabel title = new JLabel(titles.get(i));
            JLabel description = new JLabel("<html><table><tr><td width='500'>" + descriptions.get(i) + "</td></tr></table></html>");

            JButton option1 = new JButton(optionTitles.get(i).get(0) + " (" + optionVotes.get(i).get(0) + ")");
            JButton option2 = new JButton(optionTitles.get(i).get(1) + " (" + optionVotes.get(i).get(1) + ")");
            JSpinner quantity = new JSpinner(new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1));
            String tempTitle = titles.get(i);
            String optionTitle1 = optionTitles.get(i).get(0);
            String optionTitle2 = optionTitles.get(i).get(1);
            option1.addActionListener(e -> vote(tempTitle, optionTitle1, quantity));
            option2.addActionListener(e -> vote(tempTitle, optionTitle2, quantity));
            title.setAlignmentX(Component.LEFT_ALIGNMENT);
            description.setAlignmentX(Component.LEFT_ALIGNMENT);
            prediction.add(title);
            prediction.add(description);
            JPanel optionsPanel = new JPanel();
            optionsPanel.add(new JLabel("Votes (1 tBuck each):"));
            optionsPanel.add(quantity);
            optionsPanel.add(option1);
            optionsPanel.add(option2);
            optionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

            if (Objects.equals(authors.get(i), state.getUsername()) || state.getIsAdmin()) {
                JButton delete = new JButton("Delete");
                delete.setBackground(Color.red);
                delete.setForeground(Color.red);
                String targetTitle = titles.get(i);
                delete.addActionListener(e -> {
                    deleteController.execute(targetTitle);
                    controller.execute();
                });

                optionsPanel.add(delete);
            }
            prediction.add(optionsPanel);
            prediction.setAlignmentX(Component.LEFT_ALIGNMENT);
            prediction.setBorder(BorderFactory.createLineBorder(Color.black));
            field.add(prediction);
        }
        field.repaint();
        field.revalidate();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Click: " + e);
    }

    private void vote(String title, String option, JSpinner quantity) {
        if (voting || voteController == null) { return; }
        try { quantity.commitEdit(); }
        catch (java.text.ParseException ex) { JOptionPane.showMessageDialog(this, "Enter a positive whole number"); return; }
        int count = ((Number) quantity.getValue()).intValue();
        voting = true;
        logout.setEnabled(false);
        refreshPredictions.setEnabled(false);
        addPrediction.setEnabled(false);
        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() { voteController.execute(title, option, count); return null; }
            @Override protected void done() {
                try { get(); }
                catch (Exception ex) { JOptionPane.showMessageDialog(DashboardView.this, "Voting failed; refresh before retrying"); }
                finally {
                    voting = false;
                    logout.setEnabled(true);
                    refreshPredictions.setEnabled(true);
                    addPrediction.setEnabled(true);
                }
            }
        }.execute();
    }

    public void setVoteController(VotePredictionController controller) { voteController = controller; }

    public void setDashboardController(DashboardController controller) { this.controller = controller; }
    public void setDeleteController(DeletePredictionController controller) { this.deleteController = controller; }
    public void setFriendListController(FriendListController controller) { this.friendListController = controller; }
}
