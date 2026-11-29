package app;

import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import data.UserDataAccessObject;
import entity.PredictionFactory;
import interface_adapter.create_prediction.CreatePredictionController;
import interface_adapter.create_prediction.CreatePredictionPresenter;
import interface_adapter.create_prediction.CreatePredictionViewModel;
import interface_adapter.signup.SignupController;
import use_case.create_prediction.CreatePredictionInputBoundary;
import use_case.create_prediction.CreatePredictionInteractor;
import use_case.create_prediction.CreatePredictionOutputBoundary;
import use_case.signup.SignupInteractor;
import view.CreatePredictionView;
import view.SignupView;
import data.UserDataAccessObject;

public class AppBuilder {

    private final JPanel mainWindow = new JPanel();
    private final GridLayout mainLayout = new GridLayout();
    final PredictionFactory predictionFactory = new PredictionFactory();
    private CreatePredictionView createPredictionView;
    private CreatePredictionViewModel createPredictionViewModel;
    private final UserDataAccessObject userDataAccessObject;


    public AppBuilder(){ 
        try {
            userDataAccessObject = new UserDataAccessObject();
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        mainWindow.setLayout(mainLayout); 
    }



    public AppBuilder addDashboardView(){
        //the dashboard-to-be

        return this;
    }
    public AppBuilder addCreatePredictionView(){
        createPredictionViewModel = new CreatePredictionViewModel();
        createPredictionView = new CreatePredictionView(createPredictionViewModel);
        mainWindow.add(createPredictionView);
        return this;
    }

    // public AppBuilder addFetchPredictionsUseCase(){
    //     //use case that fetches list of all predictions from db
    //     return this;
    // }

    public AppBuilder createSignupView(){
        SignupInteractor signupInteractor = new SignupInteractor(userDataAccessObject);
        SignupController signupController = new SignupController(signupInteractor);
        SignupView signupView = new SignupView(signupController);   
        // signupView.
        return this;
    }

    // public AppBuilder addCreatePredictionUseCase(){
    //     final CreatePredictionOutputBoundary createPredictionOutputBoundary =
    //             new CreatePredictionPresenter(createPredictionViewModel);
    //     final CreatePredictionInputBoundary createPredictionInteractor =
    //             new CreatePredictionInteractor(predictionFactory, createPredictionOutputBoundary);
    //     CreatePredictionController controller = new CreatePredictionController(createPredictionInteractor);
    //     createPredictionView.setCreatePredictionController(controller);
    //     return this;
    // }

    public JFrame startup() {
        final JFrame application = new JFrame("UofT Polymarket");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    

        // Creates sign up interactor, controller to the interactor, view to the controller
        application.add(mainWindow);

        application.setSize(550, 250);
        application.setLocation(0,0);
        //application.setLocationRelativeTo(null);
        return application;
    }
}
