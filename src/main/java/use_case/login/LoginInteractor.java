package use_case.login;

public class LoginInteractor implements LoginInputBoundary {
    private final LoginUserDataInterface userDataAccessObject;
    private final LoginOutputBoundary loginPresenter;

    public LoginInteractor(LoginUserDataInterface userDataAccessObject,
                           LoginOutputBoundary loginPresenter) {
        this.userDataAccessObject = userDataAccessObject;
        this.loginPresenter = loginPresenter;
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
        else if (!userDataAccessObject.getUser(username)
                .getPassword().equals(password)) {
            loginPresenter.prepareFailView("Incorrect password");
        }
        else { //TEMP HOLDER
            loginPresenter.prepareSuccessView(new LoginOutputData(username,
                    userDataAccessObject.getUser(username).isAdmin()));
        }
    }


    @Override
    public void switchToSignupView() {
        loginPresenter.switchToSignupView();
    }
}
