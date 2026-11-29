package app;

import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {

        AppBuilder appBuilder = new AppBuilder();
        JFrame application = appBuilder
                .addSignupView()
                // .addCreatePredictionUseCase()
                .build();
        application.setLocationRelativeTo(null);
        application.setVisible(true);
    }
}