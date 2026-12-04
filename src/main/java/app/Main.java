package app;

import javax.swing.*;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        AppBuilder appBuilder = new AppBuilder();
        JFrame application = appBuilder
                .addLoginView()
                .addSignupView()
                .addFriendListUseCase()
                .addFriendRequestUseCases()
                .addFriendListView()
                .addFriendRequestView()
                .addCreatePredictionView()
                .addDashboardView()
                .addLoginUseCase()
                .addSignupUseCase()
                .addCreatePredictionUseCase()
                .addFetchPredictionsUseCase()
                .startup();
        application.setLocationRelativeTo(null);
        application.setVisible(true);
    }
}
