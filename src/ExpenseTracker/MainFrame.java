package ExpenseTracker;

import dashboard.DashboardPanel;
import expense.ExpensesPanel;
import profile.ProfilePanel;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private String username, university, course;

    public MainFrame(String username, String university, String course) {
        this.username = username;
        this.university = university;
        this.course = course;

        setTitle("ExpenseTracker");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(240, 240, 245));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(220, 0));

        JButton dashboardBtn = new JButton("   Dashboard");
        JButton expensesBtn = new JButton("   Expenses");
        JButton profileBtn = new JButton("   Profile");

        styleSidebarButton(dashboardBtn);
        styleSidebarButton(expensesBtn);
        styleSidebarButton(profileBtn);

        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(dashboardBtn);
        sidebar.add(expensesBtn);
        sidebar.add(profileBtn);

        // Main Content Area
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        DashboardPanel dashboard = new DashboardPanel();
        ExpensesPanel expenses = new ExpensesPanel(dashboard);
        ProfilePanel profile = new ProfilePanel(username, university, course, dashboard);

        mainPanel.add(dashboard, "dashboard");
        mainPanel.add(expenses, "expenses");
        mainPanel.add(profile, "profile");

        // Button Actions
        dashboardBtn.addActionListener(e -> cardLayout.show(mainPanel, "dashboard"));
        expensesBtn.addActionListener(e -> cardLayout.show(mainPanel, "expenses"));
        profileBtn.addActionListener(e -> cardLayout.show(mainPanel, "profile"));

        setLayout(new BorderLayout());
        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void styleSidebarButton(JButton btn) {
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 45));
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setFocusPainted(false);
    }
}