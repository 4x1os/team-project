package app;

import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppBuilder app = new AppBuilder();

            JFrame application = app
                    .addLoginView()
                    .addSignupView()
                    .addSignupUseCase()
                    .addLoginUseCase()
                    .build();

            application.pack();
            application.setLocationRelativeTo(null);
            application.setVisible(true);
        });
    }
}