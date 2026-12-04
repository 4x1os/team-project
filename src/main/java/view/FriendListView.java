package view;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.awt.event.ActionListener;
import entity.User;
import interface_adapter.friend_system.FriendListController;
import interface_adapter.friend_system.FriendListViewModel;

// is case senseitive
public class FriendListView extends JPanel {
    private final JTextField searchName;
    private JList<User> friendsGUIDisplay;
    private final DefaultListModel<User> friendsModel; // updates swing when components change
    private final FriendListController friendslistcontroller;
    private ArrayList<User> friendUsers = new ArrayList<>(); // TODO: change to draw from database insead
    private final ArrayList<String> suggestedFriendNames = new ArrayList<>();

    public FriendListView(
            FriendListController friendslistcontroller,
            FriendListViewModel friendlistvm) {
//            ActionListener clickFriendRequest) {
        this.friendslistcontroller = friendslistcontroller;
        friendlistvm.addPropertyChangeListener(evt -> {
            if ("friends".equals(evt.getPropertyName())) {
                updateFriendList(friendlistvm.getFriends());
            }
        });
        setLayout(new BorderLayout(10,10));
        // initialise parts of the view
        // search
        searchName = createSearchField(suggestedFriendNames);
        JButton searchButton = new JButton("Search");

        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        searchPanel.add(searchName, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
        JButton friendRequestPage = new JButton("See Friend Requests"); // TODO: link to other view
        friendRequestPage.addActionListener(e -> friendslistcontroller.switchToRequestView())
//        friendRequestPage.addActionListener(clickFriendRequest);
        JPanel topPanel = new JPanel(new BorderLayout(5,5));
        topPanel.add(searchPanel, BorderLayout.CENTER);
        topPanel.add(friendRequestPage, BorderLayout.SOUTH);
        add(searchPanel, BorderLayout.NORTH);

        //search button
        searchButton.addActionListener(e -> {
            String input = searchName.getText().trim();
            friendslistcontroller.execute();
        });

        // friend list
        friendsModel = new DefaultListModel<>(); // store friends as User objects
        friendsGUIDisplay = new JList<>(friendsModel);
        friendsGUIDisplay.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        friendsGUIDisplay.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                JList<?> list, Object val, int index, boolean isSelected, boolean cellFocused
            ) {
            super.getListCellRendererComponent(
                    list, val, index, isSelected, cellFocused
            );
            User u = (User) val;
            setText(u.getUsername()); // display friend name
            setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
            return this;
                }
            }
        );
        JScrollPane scroll = new JScrollPane(friendsGUIDisplay);
        scroll.setBorder(BorderFactory.createTitledBorder("Friend List"));
        add(scroll, BorderLayout.CENTER);
    }

    public static void setFriendListController(FriendListController friendListController) {
    } // TODO

    public void updateFriendList(ArrayList<User> friends) {
        friendUsers.clear();
        friendUsers.addAll(friends);
        suggestedFriendNames.clear();
        friendsModel.clear();
        for (User user : friendUsers) {
            suggestedFriendNames.add(user.getUsername());
            friendsModel.addElement(user);
        }
    }

    public static JTextField createSearchField(ArrayList<String> friends) {
        JTextField searchField = new JTextField(20);
        JPopupMenu drop = new JPopupMenu();
        drop.setFocusable(false);

        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> suggestedFriends = new JList<>(listModel);
        suggestedFriends.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        suggestedFriends.setFocusable(false);

        JScrollPane scroll = new JScrollPane(suggestedFriends);
        scroll.setBorder(null);
        drop.add(scroll);

        // pickSelection moves currently suggested selection into search field
        Runnable pickSelection = () -> {
            String selected = suggestedFriends.getSelectedValue();
            if (selected != null) {
                searchField.setText(selected);
                drop.setVisible(false);
            }
        };
        suggestedFriends.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    pickSelection.run();
                }
            }
        });

        // updates text field whenever user input changes
        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    private void updateSuggesinns() {
                        String input = searchField.getText()
                                .trim();
                        listModel.clear();
                        if (input.isEmpty()) {
                            drop.setVisible(false);
                            return;
                        }
                        for (String name : friends) {
                            if (name.contains(input)) {
                                listModel.addElement(name);
                            }
                        }
                        if (listModel.isEmpty()) {
                            drop.setVisible(false);
                            }else {
                            suggestedFriends.setSelectedIndex(0);

                            drop.setPopupSize(
                                    searchField.getWidth(),
                                    Math.min(100, listModel.size() * 10)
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
                        updateSuggesinns();
                    }
                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        updateSuggesinns();
                    }
                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        updateSuggesinns();
                    }
                }
        );
        return searchField;
    }
}
