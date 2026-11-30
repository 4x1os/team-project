package view;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import entity.User;
import interface_adapter.friend_system.FriendlistController;

public class FriendsListView extends JPanel {
    private final JTextField searchName;
    private final JButton searchButton;
    private JList friendslist;

    private final FriendlistController friendslistcontroller;
    private ArrayList<User> friendlist = new ArrayList<>();

    public FriendsListView(FriendlistController friendslistcontroller) {
        this.friendslistcontroller = friendslistcontroller;
        setLayout(new BorderLayout(10,10));

        searchName = createSearchField(new ArrayList<>());

        searchButton = new JButton("Search");

        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        searchPanel.add(searchName, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
        add(searchPanel, BorderLayout.NORTH);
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

        Runnable commitSelection = () -> {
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
                    commitSelection.run();
                }
            }
        }
        );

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
