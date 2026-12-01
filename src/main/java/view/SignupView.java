
package view;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupViewModel;
import interface_adapter.signup.SignupViewModelListener;
import interface_adapter.signup.SignupState;


public class SignupView extends JPanel implements SignupViewModelListener {
    private final JTextField usernameField;
    private final JTextField emailField;
    private final JPasswordField passwordField;
    private final JPasswordField passwordConfirm;
    private final JButton submit;
    private final JButton login;
    private SignupController signupController = null;
    private final SignupViewModel signupViewModel;

    public SignupView(SignupViewModel signupViewModel) {
        this.signupViewModel = signupViewModel;
        signupViewModel.addListener(this);

        setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        usernameField = new JTextField(20);
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        passwordConfirm = new JPasswordField(20);
        submit = new JButton(SignupViewModel.SIGNUP_BUTTON_LABEL);
        login = new JButton(SignupViewModel.TO_LOGIN_BUTTON_LABEL);

        // Add listener to Submit button
        submit.addActionListener(event -> {
            final SignupState currentState = signupViewModel.getState();

            signupController.execute(
                    currentState.getUsername(),
                    currentState.getEmail(),
                    currentState.getPassword(),
                    currentState.getRepeatPassword()
            );
        });

        // Add listener to Login button
        login.addActionListener(event -> {
            signupController.switchToLoginView();
        });

        // Register document listeners
        addUsernameListener();
        addEmailListener();
        addPasswordListener();
        addRepeatPasswordListener();

        // UofT Market logo resized and inserted below sign up form

        addUsernameListener();
        addPasswordListener();
        addRepeatPasswordListener();
        addEmailListener();
        signupViewModel.addListener(this);

        ImageIcon logo = new ImageIcon(getClass().getResource("/UoftMarket.png"));
        // Resized image
        Image resizedLogo = logo.getImage().getScaledInstance(
                300, 210, Image.SCALE_SMOOTH);
        JLabel imageLogo = new JLabel(new ImageIcon(resizedLogo));

        //Sign-up fields
        form.add(new JLabel(SignupViewModel.USERNAME_LABEL));
        form.add(usernameField);

        form.add(new JLabel(SignupViewModel.EMAIL_LABEL));
        form.add(emailField);

        form.add(new JLabel(SignupViewModel.PASSWORD_LABEL));
        form.add(passwordField);

        form.add(new JLabel(SignupViewModel.REPEAT_PASSWORD_LABEL));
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
    private void addEmailListener() {
        emailField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final SignupState currentState = signupViewModel.getState();
                currentState.setEmail(emailField.getText());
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

    @Override
    public void stateChanged() {
        final SignupState currentState = signupViewModel.getState();

        if (currentState.getUsernameError() != null) {
            JOptionPane.showMessageDialog(this, currentState.getUsernameError());
        }

        if (currentState.getEmailError() != null) {
            JOptionPane.showMessageDialog(this, currentState.getEmailError());
        }

        if (currentState.getPasswordError() != null) {
            JOptionPane.showMessageDialog(this, currentState.getPasswordError());
        }

        if (currentState.getRepeatPasswordError() != null) {
            JOptionPane.showMessageDialog(this, currentState.getRepeatPasswordError());
        }
    }

    public void setSignupController(SignupController signupController) {
        this.signupController = signupController;
    }
}
