package app;

import javax.swing.*;
import java.awt.CardLayout;
import view.SignupView;
import view.ViewManager;
import interface_adapter.ViewManagerModel;
import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupViewModel;
import use_case.signup.SignupInteractor;

public class AppBuilder {
    private final JPanel cardPanel = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    final ViewManagerModel viewManagerModel = new ViewManagerModel();
    ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);

    private SignupView signupView;
    private SignupViewModel signupViewModel;

    public AppBuilder addSignupView() {
        signupViewModel = new SignupViewModel();
        signupView = new SignupView(signupViewModel);
        cardPanel.add(signupView, SignupViewModel.VIEW_NAME);
        return this;
    }
    public AppBuilder() {
        cardPanel.setLayout(cardLayout);
    }

    public AppBuilder addSignupUseCase() {
        SignupInteractor signupInteractor = new SignupInteractor();
        SignupController signupController = new SignupController(signupInteractor);
        signupView.setSignupController(signupController);
        return this;
    }

    public JFrame startup() {
        final JFrame application = new JFrame("UofT Polymarket - Sign up");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Signup components
        SignupInteractor signupInteractor = new SignupInteractor();
        SignupController signupController = new SignupController(signupInteractor);
        SignupViewModel signupViewModel = new SignupViewModel();
        SignupView signupView = new SignupView(signupViewModel);

        signupView.setSignupController(signupController);

        application.add(signupView);
        application.setSize(550, 250);
        application.setLocation(0,0);
        //application.setLocationRelativeTo(null);
        return application;
    }
}
