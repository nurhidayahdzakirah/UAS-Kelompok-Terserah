package bank_sampah;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private static CardLayout cardLayout;
    private static JPanel mainPanel;

    public MainFrame() {

        setTitle("Bank Sampah");
        setSize(800,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new LoginPanel(), "login");
        mainPanel.add(new RegisterPanel(), "register");

        add(mainPanel);

        cardLayout.show(mainPanel, "login");

        setVisible(true);
    }

    public static void showLogin() {
        cardLayout.show(mainPanel, "login");
    }

    public static void showRegister() {
        cardLayout.show(mainPanel, "register");
    }

    public static void showDashboard(User user) {

        mainPanel.add(new DashboardPanel(user), "dashboard");
        cardLayout.show(mainPanel, "dashboard");

    }
}