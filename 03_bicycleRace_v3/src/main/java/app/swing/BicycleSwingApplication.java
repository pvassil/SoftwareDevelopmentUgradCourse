package app.swing;

import app.swing.controller.AppController;
import app.swing.view.MainFrame;
import race.init.RaceTypeFactory;

import javax.swing.SwingUtilities;

/** Wires a fresh race on the Swing event dispatch thread. */
public final class BicycleSwingApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppController controller = new AppController(new RaceTypeFactory().createRaceWithStages());
            new MainFrame(controller).setVisible(true);
        });
    }
}
