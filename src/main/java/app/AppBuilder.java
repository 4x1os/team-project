package app;

import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import data.UserDataAccessObject;
import entity.PredictionFactory;
import entity.UserFactory;
import interface_adapter.create_prediction.CreatePredictionViewModel;
import interface_adapter.login.LoginViewModel;
import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupPresenter;
import interface_adapter.signup.SignupViewModel;
import interface_adapter.ViewManagerModel;
import use_case.signup.SignupInputBoundary;
import use_case.signup.SignupInteractor;
import use_case.signup.SignupOutputBoundary;
import view.CreatePredictionView;
import view.LoginView;

import java.awt.CardLayout;
import view.SignupView;
import view.ViewManager;
import java.lang.UnsupportedOperationException;


public class AppBuilder {

    private final JPanel mainWindow = new JPanel();
    private final CardLayout mainLayout = new CardLayout();
    
    final PredictionFactory predictionFactory = new PredictionFactory();
    final UserFactory userFactory = new UserFactory();
    private CreatePredictionView createPredictionView;
    private CreatePredictionViewModel createPredictionViewModel;
    private UserDataAccessObject userDataAccessObject;

    final ViewManagerModel viewManagerModel = new ViewManagerModel();
    ViewManager viewManager = new ViewManager(mainWindow, mainLayout, viewManagerModel);
    
    private SignupView signupView;
    private SignupViewModel signupViewModel;
    private LoginViewModel loginViewModel;
    // private LoggedInViewModel loggedInViewModel;
    // private LoggedInView loggedInView;
    // private LoginView loginView;

    public AppBuilder(){ 
        mainWindow.setLayout(mainLayout); 
    }
    
    // public AppBuilder addSignUpView(){
        // throw new UnsupportedOperationException("Not implemented yet");
    // }

    public AppBuilder addSignInView(){
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public AppBuilder addDashboardView(){
        throw new UnsupportedOperationException("Not implemented yet");
    }
    public AppBuilder addCreatePredictionView(){
        createPredictionViewModel = new CreatePredictionViewModel();
        createPredictionView = new CreatePredictionView(createPredictionViewModel);
        mainWindow.add(createPredictionView);
        return this;
    }

    public AppBuilder addSignupView(){
        signupViewModel = new SignupViewModel();
        signupView = new SignupView(signupViewModel);

        // SignupController signupController = new SignupController(signupInteractor);
        // SignupView signupView = new SignupView(signupController);   
        mainWindow.add(signupView);
        return this;
    }

    public AppBuilder addSignupUseCase() {
        final SignupOutputBoundary signupOutputBoundary = new SignupPresenter(viewManagerModel,
                signupViewModel, loginViewModel);
        final SignupInputBoundary userSignupInteractor = new SignupInteractor(
                userDataAccessObject /*, signupOutputBoundary, userFactory*/);

        SignupController controller = new SignupController(userSignupInteractor);
        signupView.setSignupController(controller);
        return this;
    }

    public AppBuilder addCreatePredictionUseCase(){
        throw new UnsupportedOperationException("Not implemented yet");
    }    

    public JFrame build() {
        final JFrame application = new JFrame("UofT Polymarket");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    

        // Creates sign up interactor, controller to the interactor, view to the controller
        application.add(mainWindow);  
        application.setSize(550, 250);
        application.setLocation(0,0);


        viewManagerModel.setState(SignupViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();

        //application.setLocationRelativeTo(null);
        return application;
    }
}
