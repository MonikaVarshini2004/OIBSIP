
package onlinereservation;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Create database tables before opening the application
        Database.initializeDatabase();

        // Start the application
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
