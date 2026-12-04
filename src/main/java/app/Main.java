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
                .addFriendListUseCase()
                .addFriendRequestUseCases()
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
