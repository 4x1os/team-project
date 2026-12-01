package view;

import interface_adapter.ViewManagerModel;
import interface_adapter.ViewManagerModelListener;

import javax.swing.*;
import java.awt.*;

public class ViewManager implements ViewManagerModelListener{
    private final CardLayout cardLayout;
    private final JPanel views;
    private final ViewManagerModel viewManagerModel;

    public ViewManager(JPanel views, CardLayout cardLayout,
                       ViewManagerModel viewManagerModel) {
        this.views = views;
        this.cardLayout = cardLayout;
        this.viewManagerModel = viewManagerModel;
        this.viewManagerModel.addListener(this);
    }

    // Resizes when navigating through different screens
    @Override
    public void viewChanged() {
        cardLayout.show(views, viewManagerModel.getCurrentViewName());

        for (Component component : views.getComponents()) {
            if (component.isVisible()) {
                views.setPreferredSize(component.getPreferredSize());
            }
        }

        Window window = SwingUtilities.getWindowAncestor(views);
        if (window != null) {
            window.pack();
        }
    }
}
