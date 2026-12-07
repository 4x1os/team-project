package view;
import entity.User;
import interface_adapter.friend_system.FriendRequestController;
import interface_adapter.friend_system.FriendRequestViewModel;
import interface_adapter.friend_system.SearchAllUsersController;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class FriendRequestView extends JPanel {
    private final FriendRequestViewModel viewModel;
    private FriendRequestController controller;
    private final DefaultListModel<User> pendingRequestModel;
    private final DefaultListModel<User> incomingRequestModel;
    private final JList<User> pendingRequestList;
    private final JList<User> incomingRequestList;
    private final ArrayList<String> allUsers = new ArrayList<>();
    private JTextField searchUser;
    private SearchAllUsersController searchAllUsersController;

    public FriendRequestView(FriendRequestViewModel viewModel) {
        viewModel.addPropertyChangeListener(evt -> {
            if ("allUsers".equals(evt.getPropertyName())) {
                updateUserList(viewModel.getAllUsers());
            }
        });
        viewModel.addPropertyChangeListener(evt -> {
            if ("message".equals(evt.getPropertyName())) {
                String message = viewModel.getMessage();
                if (message != null && !message.isBlank()) {
                    JOptionPane.showMessageDialog(
                            this,
                            message,
                            "Friend Request Outcome",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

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

        JButton friendlistpage = new JButton("See friendlist");
        friendlistpage.addActionListener(e -> {
            controller.switchToListView();
        });

        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        JButton searchButton = new JButton("Search for user");
        searchUser = createSearchField(allUsers, controller);
        searchButton.addActionListener(e -> {
            String username = searchUser.getText().trim();
            if (!username.isEmpty()) { }
        });
        searchPanel.add(searchButton, BorderLayout.EAST);
        searchPanel.add(searchUser, BorderLayout.CENTER);

        JPanel toppanel = new JPanel();
        toppanel.add(friendlistpage);
        toppanel.add(searchPanel);
        add(toppanel, BorderLayout.NORTH);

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
        pendingRequestPanel.setBorder(BorderFactory.createTitledBorder("Pending Requests"));
        pendingRequestButtonPanel.add(new JScrollPane(pendingRequestList), BorderLayout.CENTER);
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
                controller.reject(u.getUsername());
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
            if ("".equals(evt.getPropertyName())) {
                updateList(pendingRequestModel, viewModel.getPendingRequests());
                updateList(incomingRequestModel, viewModel.getIncomingRequests());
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

    private void updateUserList(ArrayList<String> users) {
        allUsers.clear();
        allUsers.addAll(users);
        System.out.println("usernames fetched: " + allUsers);
    }

    public JTextField createSearchField(ArrayList<String> users, FriendRequestController controller) {
        JTextField searchField = new JTextField(20);
        JPopupMenu drop = new JPopupMenu();
        drop.setFocusable(false);

        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> suggestedUsers = new JList<>(listModel);
        suggestedUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        suggestedUsers.setFocusable(false);

        JScrollPane scroll = new JScrollPane(suggestedUsers);
        scroll.setBorder(null);
        drop.add(scroll);

        suggestedUsers.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    String selected = suggestedUsers.getSelectedValue();
                    if (selected != null) {
                            sendRequest(selected);
                            searchField.setText("");
                            drop.setVisible(false);
                        }
                    }
                }
            }
        );

        // updates text field whenever user input changes
        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    private void updateSuggestions() {
                        String input = searchField.getText()
                                .trim();
                        listModel.clear();
                        if (input.isEmpty()) {
                            drop.setVisible(false);
                            return;
                        }
                        for (String user : new ArrayList<>(users)) {
                            if (user.contains(input)) {
                                listModel.addElement(user);
                            }
                        }
                        if (listModel.isEmpty()) {
                            drop.setVisible(false);
                        }else {
                            suggestedUsers.setSelectedIndex(0);

                            drop.setPopupSize(
                                    searchField.getWidth(),
                                    Math.min(100, listModel.size() * 50)
                            );
                            if (searchField.isShowing()) {
                                drop.show(
                                        searchField,
                                        0,
                                        searchField.getHeight()
                                );
                            }
                        }
                    }

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        updateSuggestions();
                    }
                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        updateSuggestions();
                    }
                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        updateSuggestions();
                    }
                }
        );
        return searchField;
    }

    public void setSearchAllUsersController(SearchAllUsersController controller) {
        this.searchAllUsersController = controller;
        this.searchAllUsersController.execute();
    }

    private void sendRequest(String selected) {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Send " + selected + " a friend request?",
                "Friend Request",
                JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            controller.send(selected);
        }
    }
}
