package view;
import entity.User;
import interface_adapter.friend_system.FriendRequestController;
import interface_adapter.friend_system.FriendRequestViewModel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.Consumer;

public class FriendRequestView extends JPanel {
    private final FriendRequestViewModel viewModel;
    private FriendRequestController controller;
    private final DefaultListModel<User> pendingRequestModel;
    private final DefaultListModel<User> incomingRequestModel;
    private final JList<User> pendingRequestList;
    private final JList<User> incomingRequestList;

    public FriendRequestView(FriendRequestViewModel viewModel) {
        DefaultListCellRenderer renderer = new DefaultListCellRenderer(){
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object val,
                    int index,
                    boolean isSelected,
                    boolean hasFocus
            ) {
                super.getListCellRendererComponent(list, val, index, isSelected, hasFocus);
                User u = (User) val;
                setText(u.getUsername());
                return this;
            }
        };
        setLayout(new GridLayout(2, 1, 10, 10));
        pendingRequestModel = new DefaultListModel<>();
        pendingRequestList = new JList<>(pendingRequestModel);
        pendingRequestList.setCellRenderer(renderer);
        JButton cancel = new JButton("Cancel request");
        cancel.addActionListener(e -> {
            User u = pendingRequestList.getSelectedValue();
            if (u != null) { controller.cancel(u.getUsername()); }
        });
        JPanel pendingRequestButtonPanel = new JPanel();
        pendingRequestButtonPanel.add(cancel);
        JPanel pendingRequestPanel = new JPanel(new BorderLayout());
        pendingRequestPanel.add(pendingRequestButtonPanel, BorderLayout.SOUTH);
        add(pendingRequestPanel);

        incomingRequestModel = new DefaultListModel<>();
        incomingRequestList = new JList<>(incomingRequestModel);
        incomingRequestList.setCellRenderer(renderer);

        JPanel incomingRequestPanel = new JPanel(new BorderLayout());
        incomingRequestPanel.setBorder(BorderFactory.createTitledBorder("Incoming Friend Requests"));
        JPanel incomingRequestButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton accept = new JButton("Accept");
        accept.addActionListener(e -> {
            User u = incomingRequestList.getSelectedValue();
            if (u != null) {
                controller.accept(u.getUsername());
                incomingRequestModel.removeElement(u);
            }
        });

        JButton reject = new JButton("Reject");
        reject.addActionListener( e -> {
            User u = incomingRequestList.getSelectedValue();
            if (u != null) {
                controller.accept(u.getUsername());
                incomingRequestModel.removeElement(u);
            }
        });
        incomingRequestButtonPanel.add(accept);
        incomingRequestButtonPanel.add(reject);
        incomingRequestPanel.add(new JScrollPane(incomingRequestList), BorderLayout.CENTER);
        incomingRequestPanel.add(incomingRequestButtonPanel, BorderLayout.SOUTH);
        add(incomingRequestPanel);

        this.viewModel = viewModel;
        viewModel.addPropertyChangeListener(evt -> {
            if ("incomingRequests".equals(evt.getPropertyName())) {
                updateList(incomingRequestModel, viewModel.getIncomingRequests());
            }
            if ("pendingRequests".equals(evt.getPropertyName())) {
                updateList(pendingRequestModel, viewModel.getPendingRequests());
            }
        });
    }

    public void setController(FriendRequestController friendRequestController) {
        this.controller = friendRequestController;
    }
    private void updateList(DefaultListModel<User> model, ArrayList<User> users) {
        model.clear();
        for (User u : users) {
            model.addElement(u);
        }
    }
}
