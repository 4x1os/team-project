package use_case.login;
import entity.User;

import use_case.session.Session;

public class LoginInteractor implements LoginInputBoundary {
    private final LoginUserDataInterface userDataAccessObject;
    private final LoginOutputBoundary loginPresenter;
    private final Session sessionState;

    public LoginInteractor(LoginUserDataInterface userDataAccessObject,
                           LoginOutputBoundary loginPresenter,
                           Session sessionState) {
        this.userDataAccessObject = userDataAccessObject;
        this.loginPresenter = loginPresenter;
        this.sessionState = sessionState;
    }

    @Override
    public void execute(LoginInputData loginInputData) {
        final String username = loginInputData.getUsername();
        final String password = loginInputData.getPassword();

        // LOGIN LOGIC
        if (username.isBlank()) {
            loginPresenter.prepareFailView("Username cannot be empty");
        }
        else if (password.isBlank()) {
            loginPresenter.prepareFailView("Password cannot be empty");
        }
        else if (!userDataAccessObject.usernameExists(username)) {
            loginPresenter.prepareFailView("Account does not exist");
        }
        else {
            final User user = userDataAccessObject.getUser(username);

            if (!user.getPassword().equals(password)) {
                loginPresenter.prepareFailView("Incorrect password");
            }
            else {
                userDataAccessObject.setCurrentUsername(username);
                sessionState.setUsername(username);

                loginPresenter.prepareSuccessView(
                        new LoginOutputData(username, user.getTBucks(), user.isAdmin()));
            }
        }
    }


    @Override
    public void switchToSignupView() {
        loginPresenter.switchToSignupView();
    }
}
