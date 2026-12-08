package app;

import javax.swing.*;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        AppBuilder appBuilder = new AppBuilder();
        JFrame application = appBuilder
                .addLoginView()
                .addSignupView()
                .addFriendListView()
                .addFriendRequestView()
                .addCreatePredictionView()
                .addDashboardView()
                .addCreatePredictionView()
                .addLoginUseCase()
                .addSignupUseCase()
                .addFriendRequestUseCases()
                .addFriendListUseCase()
                .addCreatePredictionUseCase()
                .addDeletePredictionUseCase()
                .addFetchPredictionsUseCase()
                .addSearchAllUsersView()
                .addVotePredictionUseCase()
                .startup();
        application.setLocationRelativeTo(null);
        application.setVisible(true);
    }
}