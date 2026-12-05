package interface_adapter.login;

import data.FriendshipDataAccessObject;
import interface_adapter.ViewManagerModel;
import interface_adapter.dashboard.DashboardViewModel;
import interface_adapter.signup.SignupViewModel;
import use_case.login.LoginOutputBoundary;
import use_case.login.LoginOutputData;

public class LoginPresenter implements LoginOutputBoundary {
    private final ViewManagerModel viewManagerModel;
    private final LoginViewModel loginViewModel;

    public LoginPresenter(ViewManagerModel viewManagerModel,
                          LoginViewModel loginViewModel) {
        this.viewManagerModel = viewManagerModel;
        this.loginViewModel = loginViewModel;
    }

    @Override
    // CONNECT TO KADEN DASHBOARD
    public void prepareSuccessView(LoginOutputData loginOutputData) {
        final LoginState loginState = loginViewModel.getState();

        loginState.setLoginError(null);
        System.out.println("Credentials verified for: "
                + loginOutputData.getUsername());
        loginViewModel.notifyStateChanged();

        viewManagerModel.setState(DashboardViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
    @Override
    public void prepareFailView(String errorMessage) {
        final LoginState loginState = loginViewModel.getState();

        loginState.setLoginError(errorMessage);

        loginViewModel.notifyStateChanged();
    }

    @Override
    public void switchToSignupView() {
        viewManagerModel.setState(SignupViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
