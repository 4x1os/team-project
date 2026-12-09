package app;

import data_access.CurrentUserDataAccess;
import javax.swing.*;
import java.awt.CardLayout;

import data_access.FriendshipDataAccessObject;
import interface_adapter.friend_system.*;
import use_case.FriendshipDataAccessInterface;
import use_case.friend_list.FriendListInputBoundary;
import use_case.friend_list.FriendListInteractor;
import use_case.friend_list.FriendListOutputBoundary;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputBoundary;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInteractor;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInteractor;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputBoundary;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInteractor;
import use_case.friend_request.search_all_users.SearchAllUsersInputBoundary;
import use_case.friend_request.search_all_users.SearchAllUsersInteractor;
import use_case.friend_request.search_all_users.SearchAllUsersOutputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestInputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestInteractor;
import use_case.friend_request.FriendRequestOutputBoundary;
import interface_adapter.friend_system.FriendRequestPresenter;
import use_case.login.LoginOutputData;
import use_case.session.Session;
import view.*;
import database.Database;
import data_access.PredictionDataAccess;
import data_access.UserDataAccess;
import entity.PredictionFactory;
import entity.UserFactory;
import interface_adapter.ViewManagerModel;
import interface_adapter.create_prediction.CreatePredictionController;
import interface_adapter.create_prediction.CreatePredictionPresenter;
import interface_adapter.create_prediction.CreatePredictionViewModel;
import interface_adapter.dashboard.DashboardController;
import interface_adapter.dashboard.DashboardPresenter;
import interface_adapter.dashboard.DashboardViewModel;
import interface_adapter.dashboard.DeletePredictionController;
import interface_adapter.dashboard.VotePredictionController;
import use_case.vote_prediction.VotePredictionInteractor;
import interface_adapter.login.LoginController;
import interface_adapter.login.LoginPresenter;
import interface_adapter.login.LoginViewModel;
import interface_adapter.signup.SignupPresenter;
import interface_adapter.signup.SignupViewModel;
import use_case.create_prediction.CreatePredictionInputBoundary;
import use_case.create_prediction.CreatePredictionInteractor;
import use_case.create_prediction.CreatePredictionOutputBoundary;
import use_case.delete_prediction.DeletePredictionInputBoundary;
import use_case.delete_prediction.DeletePredictionInteractor;
import use_case.delete_prediction.DeletePredictionOutputBoundary;
import use_case.fetch_predictions.FetchPredictionsInputBoundary;
import use_case.fetch_predictions.FetchPredictionsInteractor;
import use_case.fetch_predictions.FetchPredictionsOutputBoundary;
import use_case.login.LoginInputBoundary;
import use_case.login.LoginInteractor;
import use_case.login.LoginOutputBoundary;
import use_case.signup.*;
import interface_adapter.signup.SignupController;

import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class AppBuilder {

    private final JPanel mainWindow = new JPanel();
    private final CardLayout mainLayout = new CardLayout();
    final PredictionFactory predictionFactory = new PredictionFactory();
    final UserFactory userFactory = new UserFactory();
    final ViewManagerModel viewManagerModel = new ViewManagerModel();
    ViewManager viewManager = new ViewManager(mainWindow, mainLayout, viewManagerModel);


    private Database database = new Database();

    private PredictionDataAccess predictionDataAccessObject = new PredictionDataAccess(database.getDatabase());

    private UserDataAccess userDataAccessObject = new UserDataAccess(database.getDatabase());

    private Session session = new Session();

    private CreatePredictionView createPredictionView;
    private CreatePredictionViewModel createPredictionViewModel;
    private DashboardController dashboardController;
    private DashboardView dashboardView;
    private DashboardViewModel dashboardViewModel;
    private SignupView signupView;
    private SignupViewModel signupViewModel;
    private LoginView loginView;
    private LoginViewModel loginViewModel;

    private FriendListView friendsListView;
    private FriendListViewModel friendListViewModel;
    private FriendRequestView friendRequestView;
    private FriendRequestViewModel friendRequestViewModel;
    private FriendshipDataAccessObject friendshipDAO;


    public AppBuilder() throws IOException {
        mainWindow.setLayout(mainLayout);
        initFriendshipDAO();
    }

    public AppBuilder addDashboardView(){

        dashboardViewModel = new DashboardViewModel();
        dashboardView = new DashboardView(dashboardViewModel);
        mainWindow.add(dashboardView, DashboardViewModel.VIEW_NAME);

        return this;
    }
    public void initFriendshipDAO() {
        friendshipDAO =
                new FriendshipDataAccessObject(
                        database.getDatabase(),
                        userDataAccessObject,
                        session
                );
    }
    public AppBuilder addCreatePredictionView(){
        createPredictionViewModel = new CreatePredictionViewModel();
        createPredictionView =
                new CreatePredictionView(
                        createPredictionViewModel,
                        dashboardViewModel
                );
        mainWindow.add(createPredictionView, CreatePredictionViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addSignupView(){
        signupViewModel = new SignupViewModel();
        signupView = new SignupView(signupViewModel);
        mainWindow.add(signupView, SignupViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addLoginView(){
        loginViewModel = new LoginViewModel();
        loginView = new LoginView(loginViewModel);
        mainWindow.add(loginView, LoginViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addSignupUseCase(){
        FriendshipDataAccessInterface signupFriendshipDAO = friendshipDAO;
        final SignupOutputBoundary signupOutputBoundary =
                new SignupPresenter(
                        viewManagerModel,
                        signupViewModel,
                        loginViewModel
                );
        final SignupInputBoundary signupInteractor =
                new SignupInteractor(
                        userDataAccessObject,
                        signupFriendshipDAO,
                        signupOutputBoundary,
                        userFactory
                );
        SignupController controller =
                new SignupController(signupInteractor);
        signupView.setSignupController(controller);
        return this;
    }

    public AppBuilder addLoginUseCase(){
        final LoginOutputBoundary loginPresenter =
                new LoginPresenter(viewManagerModel, loginViewModel, dashboardViewModel);
        final LoginOutputBoundary loginOutputBoundary =
                new LoginOutputBoundary() {
                    @Override
                    public void prepareSuccessView(LoginOutputData data) {
                        session.setFriendDAO(friendshipDAO);
                        session.updateFriendDAO(data.getUsername());
                        loginPresenter.prepareSuccessView(data);
                    }
                    @Override
                    public void prepareFailView(String errorMessage) {
                        loginPresenter.prepareFailView(errorMessage);
                    }
                    @Override
                    public void switchToSignupView() {
                        loginPresenter.switchToSignupView();
                    }
                };


        final LoginInputBoundary loginInteractor =
                new LoginInteractor(userDataAccessObject, loginOutputBoundary, session);
        LoginController controller = new LoginController(loginInteractor);
        loginView.setLoginController(controller);
        return this;
    }

    public AppBuilder addCreatePredictionUseCase() {
        final CreatePredictionOutputBoundary createPredictionOutputBoundary =
                new CreatePredictionPresenter(createPredictionViewModel, viewManagerModel);
        final CreatePredictionInputBoundary createPredictionInteractor =
                new CreatePredictionInteractor(predictionFactory, createPredictionOutputBoundary,predictionDataAccessObject);
        CreatePredictionController controller = new CreatePredictionController(createPredictionInteractor);
        createPredictionView.setCreatePredictionController(controller);
        return this;
    }

    public AppBuilder addDeletePredictionUseCase(){
        final DeletePredictionOutputBoundary deletePredictionOutputBoundary =
                new DashboardPresenter(dashboardViewModel, viewManagerModel);
        final DeletePredictionInputBoundary deletePredictionInteractor =
                new DeletePredictionInteractor(deletePredictionOutputBoundary, predictionDataAccessObject);
        DeletePredictionController controller = new DeletePredictionController(deletePredictionInteractor);
        dashboardView.setDeleteController(controller);
        return this;
    }

    public AppBuilder addFriendListUseCase() {
        final FriendListOutputBoundary friendListOutputBoundary =
                new FriendListPresenter(
                        friendListViewModel,
                        viewManagerModel
                );
        final FriendListInputBoundary friendListInteractor =
                new FriendListInteractor(
                        friendshipDAO,
                        friendListOutputBoundary
                );
        FriendListController friendListController =
                new FriendListController(
                        friendListInteractor,
                        viewManagerModel
                );
        friendsListView.setFriendListController(friendListController);
        dashboardView.setFriendListController(friendListController);
        return this;
    }

    public AppBuilder addFriendRequestView() {
        friendRequestViewModel = new FriendRequestViewModel();
        friendRequestView = new FriendRequestView(friendRequestViewModel);
        mainWindow.add(friendRequestView, FriendRequestViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addFriendListView() {
        friendListViewModel = new FriendListViewModel();
        friendsListView = new FriendListView(friendListViewModel);
        mainWindow.add(friendsListView, FriendListViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addFriendRequestUseCases() {
        final FriendRequestOutputBoundary friendRequestOutputBoundary =
                new FriendRequestPresenter(
                        friendRequestViewModel,
                        viewManagerModel
                );
        final AcceptFriendRequestInputBoundary acceptInteractor =
                new AcceptFriendRequestInteractor(
                        friendshipDAO,
                        userDataAccessObject,
                        friendRequestOutputBoundary
                );
        final CancelFriendRequestInputBoundary cancelInteractor =
                new CancelFriendRequestInteractor(
                        friendshipDAO,
                        userDataAccessObject,
                        friendRequestOutputBoundary
                );
        final RejectFriendRequestInputBoundary rejectInteractor =
                new RejectFriendRequestInteractor(
                        friendshipDAO,
                        userDataAccessObject,
                        friendRequestOutputBoundary,
                        session
                );
        final SendFriendRequestInputBoundary sendInteractor =
                new SendFriendRequestInteractor(
                        friendshipDAO,
                        userDataAccessObject,
                        friendRequestOutputBoundary,
                        session
                );
        FriendRequestController friendRequestController =
                new FriendRequestController(
                        acceptInteractor,
                        cancelInteractor,
                        rejectInteractor,
                        sendInteractor,
                        viewManagerModel,
                        session
                );
        friendRequestView.setController(friendRequestController);
        return this;
    }

    public AppBuilder addSearchAllUsersView() {
        final SearchAllUsersOutputBoundary searchAllUsersOutputPresenter =
                new SearchAllUsersPresenter(friendRequestViewModel);
        final SearchAllUsersInputBoundary searchAllUsersInteractor =
                new SearchAllUsersInteractor(
                        userDataAccessObject,
                        searchAllUsersOutputPresenter
                );
        final SearchAllUsersController searchAllUsersController =
                new SearchAllUsersController(searchAllUsersInteractor);
        friendRequestView.setSearchAllUsersController(searchAllUsersController);
        return this;
    }

    public AppBuilder addFetchPredictionsUseCase(){
        final FetchPredictionsOutputBoundary fetchPredictionsOutputBoundary =
                new DashboardPresenter(dashboardViewModel, viewManagerModel);
        final FetchPredictionsInputBoundary fetchPredictionsInteractor =
                new FetchPredictionsInteractor(fetchPredictionsOutputBoundary, predictionDataAccessObject);
        DashboardController controller = new DashboardController(fetchPredictionsInteractor, () -> userDataAccessObject.setCurrentUsername(null));
        dashboardController = controller;
        dashboardView.setDashboardController(controller);
        return this;
    }

    public AppBuilder addVotePredictionUseCase() {
        DashboardPresenter presenter = new DashboardPresenter(dashboardViewModel, viewManagerModel, () -> dashboardController.execute());
        dashboardView.setVoteController(new VotePredictionController(
                new VotePredictionInteractor(predictionDataAccessObject, presenter), userDataAccessObject::getCurrentUsername));
        return this;
    }

    public JFrame startup() {
        final JFrame application = new JFrame("UofT Polymarket");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        application.add(mainWindow);

        viewManagerModel.setState(SignupViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();

        application.setSize(800, 400);
        application.setLocation(0,0);
        //application.setLocationRelativeTo(null);
        return application;
    }
}