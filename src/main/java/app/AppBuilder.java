package app;

import javax.swing.*;
import java.awt.CardLayout;

import data.CurrentUserDataAccess;
import data.FileUserFriendshipsDataAccessObject;
import interface_adapter.friend_system.*;
import use_case.friend_list.FriendListInteractor;
import use_case.friend_list.FriendListOutputBoundary;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInputBoundary;
import use_case.friend_request.accept_friend_request.AcceptFriendRequestInteractor;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInputBoundary;
import use_case.friend_request.cancel_friend_request.CancelFriendRequestInteractor;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInputBoundary;
import use_case.friend_request.reject_friend_request.RejectFriendRequestInteractor;
import use_case.friend_request.send_friend_request.SendFriendRequestInputBoundary;
import use_case.friend_request.send_friend_request.SendFriendRequestInteractor;
import use_case.friend_request.FriendRequestOutputBoundary;
import view.*;

import data.Database;
import data.UserDataAccessObject;

import interface_adapter.ViewManagerModel;

import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupViewModel;
import interface_adapter.signup.SignupPresenter;

import interface_adapter.login.LoginController;
import interface_adapter.login.LoginViewModel;
import interface_adapter.login.LoginPresenter;

import use_case.signup.SignupInteractor;
import use_case.signup.SignupInputBoundary;

// Need DAO
// import use_case.signup.SignupUserDataInterface;

import use_case.signup.SignupOutputBoundary;
import use_case.login.LoginInteractor;
import use_case.login.LoginInputBoundary;
import use_case.login.LoginOutputBoundary;

import entity.UserFactory;
// TEMP //


public class AppBuilder {
    private final JPanel cardPanel = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    final UserFactory userFactory = new UserFactory();

    //TEMP//
    // private final FileUserDataAccessObject userDataAccessObject =
    //         new FileUserDataAccessObject("temp_data_storage_TAM.csv", userFactory);

    final ViewManagerModel viewManagerModel = new ViewManagerModel();
    ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);

    private Database database = new Database();
    private UserDataAccessObject userDataAccessObject = new UserDataAccessObject(database.getDatabase());

    private SignupView signupView;
    private SignupViewModel signupViewModel;

    private LoginView loginView;
    private LoginViewModel loginViewModel;

    private FriendListView friendsListView;
    private FriendListViewModel friendListViewModel;

    private FriendRequestView friendRequestView;
    private FriendRequestViewModel friendRequestViewModel;

    private CurrentUserDataAccess currentUser = new CurrentUserDataAccess();
    private FileUserFriendshipsDataAccessObject friendshipDAO = new FileUserFriendshipsDataAccessObject();
    // todo: parameters for these two

    public AppBuilder addSignupView() {
        signupViewModel = new SignupViewModel();
        signupView = new SignupView(signupViewModel);
        cardPanel.add(signupView, SignupViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addLoginView() {
        loginViewModel = new LoginViewModel();
        loginView = new LoginView(loginViewModel);
        cardPanel.add(loginView, LoginViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder() {
        cardPanel.setLayout(cardLayout);
    }

    public AppBuilder addSignupUseCase() {
        final SignupOutputBoundary signupOutputBoundary =
                new SignupPresenter(viewManagerModel,
                        signupViewModel, loginViewModel);

        final SignupInputBoundary signupInteractor =
                new SignupInteractor(
                        userDataAccessObject,
                        signupOutputBoundary,
                        userFactory);

        SignupController signupController =
                new SignupController(signupInteractor);

        signupView.setSignupController(signupController);
        return this;
    }

    public AppBuilder addLoginUseCase() {
        final LoginOutputBoundary loginOutputBoundary =
                new LoginPresenter(viewManagerModel, loginViewModel);

        final LoginInputBoundary loginInteractor =
                new LoginInteractor(userDataAccessObject, loginOutputBoundary, currentUser, friendshipDAO);

        LoginController loginController =
                new LoginController(loginInteractor);

        loginView.setLoginController(loginController);
        return this;
    }

    public AppBuilder addFriendListUseCase() {
        friendListViewModel = new FriendListViewModel();
        final FriendListOutputBoundary friendListOutputBoundary =
                new FriendListPresenter(friendListViewModel, viewManagerModel);
        final FriendListInteractor friendListInteractor =
                new FriendListInteractor(friendshipDAO, friendListOutputBoundary); // TODO: pretend this works idk
        FriendListController friendListController =
                new FriendListController(friendListInteractor, viewManagerModel);
        friendsListView = new FriendListView(friendListController, friendListViewModel);
        return this;
    }

    public AppBuilder addFriendRequestUseCases() {
        friendRequestViewModel = new FriendRequestViewModel();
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
                        friendRequestOutputBoundary
                );
        final SendFriendRequestInputBoundary sendInteractor =
                new SendFriendRequestInteractor(
                        friendshipDAO,
                        userDataAccessObject,
                        friendRequestOutputBoundary
                );
        FriendRequestController friendRequestController =
                new FriendRequestController(
                        acceptInteractor,
                        cancelInteractor,
                        rejectInteractor,
                        sendInteractor,
                        currentUser
                );
        friendRequestView.setController(friendRequestController);
        return this;
    } // todo: something heree. needs to eb done

    public JFrame build() {
        final JFrame application = new JFrame("UofT Polymarket");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        application.add(cardPanel);

        viewManagerModel.setState(SignupViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();

        return application;
    }
}