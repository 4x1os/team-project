package view;
import entity.User;
import interface_adapter.friend_system.FriendRequestController;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.Consumer;

public class FriendRequestView extends JPanel {
    private final DefaultListModel<User> pendingRequestModel;
    private final DefaultListModel<User> incomingRequestModel;
    private final JList<User> pendingRequestList;
    private final JList<User> incomingRequestList;

    public FriendRequestView(
            ArrayList<User> pendingRequests,
            ArrayList<User> incomingRequests,
            Consumer<User> acceptRequest,
            Consumer<User> rejectRequest
    ) {
        setLayout(new GridLayout(2, 1, 10, 10));
        pendingRequestModel = new DefaultListModel<>();
        pendingRequestList = new JList<>(pendingRequestModel);
        JScrollPane pendingRequestScroll = new JScrollPane(pendingRequestList);

        incomingRequestModel = new DefaultListModel<>();
        incomingRequestList = new JList<>(incomingRequestModel);
        incomingRequestList.setCellRenderer(new DefaultListCellRenderer(){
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
        });
        JPanel incomingRequestPanel = new JPanel(new BorderLayout());
        incomingRequestPanel.setBorder(BorderFactory.createTitledBorder("Incoming Friend Requests"));
        JPanel incomingRequestButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton accept = new JButton("Accept");
        accept.addActionListener(e -> {
            User u = incomingRequestList.getSelectedValue();
            if (u != null) {
                acceptRequest.accept(u);
                incomingRequestModel.removeElement(u);
            } else {
                // TODO: error message
            }
        });

        JButton reject = new JButton("Reject");
            User u = incomingRequestList.getSelectedValue();
            if (u != null) {
                rejectRequest.accept(u); // TODO: implement case for this
                incomingRequestModel.removeElement(u);
            } else {
                // TODO: error message
            }

        incomingRequestPanel.add(new JScrollPane(incomingRequestList), BorderLayout.CENTER);
        incomingRequestPanel.add(incomingRequestButtonPanel, BorderLayout.SOUTH);
    }

    public void setController(FriendRequestController friendRequestController) {
        // TOODO: set contorler
    }
    // TODO: updates, refreshes, lists
}
