
package view;

import javax.swing.*;
import javax.swing.event.DocumentListener;

import java.awt.*;
// import java.awt.event.ActionListener;

import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupViewModel;
import interface_adapter.signup.SignupViewModelListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import interface_adapter.signup.SignupState;

public class SignupView extends JPanel implements ActionListener, SignupViewModelListener {
    private final JTextField usernameField;
    private final JTextField emailField;
    private final JPasswordField passwordField;
    private final JPasswordField passwordConfirm;
    private final JButton submit;
    private final JButton login;
    private final SignupViewModel signupViewModel;
    private SignupController signupController = null;


    public SignupView(SignupViewModel signupViewModel) {
        this.signupViewModel = signupViewModel;

        setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        usernameField = new JTextField(20);
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        passwordConfirm = new JPasswordField(20);
        submit = new JButton("Sign up");
        login = new JButton("Have an account? Login here");

        // Add listener to Submit button
        submit.addActionListener(event -> {
            new ActionListener() {
                public void actionPerformed(ActionEvent evt) {
                    if (evt.getSource().equals(submit)) {
                        final SignupState currentState = signupViewModel.getState();
                        signupController.execute(
                                currentState.getUsername(),
                                currentState.getPassword(),
                                currentState.getRepeatPassword(),
                                currentState.getEmail()
                        );
                    }
                };
            };
        });

        // login.addActionListener(
        //     new ActionListener() {
        //         public void actionPerformed(ActionEvent evt) {
        //             signupController.switchToLoginView();
        //         }
        //     }
        // );
        // UofT Market logo resized and inserted below sign up form

        addUsernameListener();
        addPasswordListener();
        addRepeatPasswordListener();
        addEmailListener();

        ImageIcon logo = new ImageIcon(getClass().getResource("/UoftMarket.png"));
        // Resized image
        Image resizedLogo = logo.getImage().getScaledInstance(
                300, 210, Image.SCALE_SMOOTH);
        JLabel imageLogo = new JLabel(new ImageIcon(resizedLogo));

        //Sign-up fields
        form.add(new JLabel("Username:"));
        form.add(usernameField);

        form.add(new JLabel("Email:"));
        form.add(emailField);

        form.add(new JLabel("Password:"));
        form.add(passwordField);

        form.add(new JLabel("Password Confirm:"));
        form.add(passwordConfirm);

        form.add(login);
        form.add(submit);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPanel.add(form);
        add(topPanel, BorderLayout.NORTH);

        add(imageLogo, BorderLayout.CENTER);
    }
    
    private void addUsernameListener() {
        usernameField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final SignupState currentState = signupViewModel.getState();
                currentState.setUsername(usernameField.getText());
                signupViewModel.setState(currentState);
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                documentListenerHelper();
            }
        });
    }
    private void addPasswordListener() {
        passwordField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final SignupState currentState = signupViewModel.getState();
                currentState.setPassword(new String(passwordField.getPassword()));
                signupViewModel.setState(currentState);
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                documentListenerHelper();
            }
        });
    }

    private void addRepeatPasswordListener() {
        passwordConfirm.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final SignupState currentState = signupViewModel.getState();
                currentState.setRepeatPassword(new String(passwordConfirm.getPassword()));
                signupViewModel.setState(currentState);
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                documentListenerHelper();
            }
        });
    }

    private void addEmailListener() {
        emailField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final SignupState currentState = signupViewModel.getState();
                currentState.setEmail(new String(emailField.getText()));
                signupViewModel.setState(currentState);
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                documentListenerHelper();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(this, "Cancel not implemented yet.");
    }

    @Override
    public void stateChanged() {
        if (signupViewModel.getState().getUsernameError() != null) {
            JOptionPane.showMessageDialog(this, signupViewModel.getState().getUsernameError());
        }
    }
    
    public void setSignupController(SignupController controller) {
        this.signupController = controller;
    }
}
