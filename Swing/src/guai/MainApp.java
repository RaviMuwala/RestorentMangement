package guai;

import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminLogin login = new AdminLogin();
            login.setVisible(true);
        });
    }
}
