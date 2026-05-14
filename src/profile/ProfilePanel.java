package profile;

import dashboard.DashboardPanel;
import javax.swing.*;
import java.awt.*;

public class ProfilePanel extends JPanel {

    private String username, university, course;
    private DashboardPanel dashboardPanel;
    private JTextField budgetField;

    public ProfilePanel(String username, String university, String course, DashboardPanel dashboard) {
        this.username = username;
        this.university = university;
        this.course = course;
        this.dashboardPanel = dashboard;

        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        setBackground(new Color(245, 245, 250));

        // Profile Information
        JPanel profileInfo = new JPanel();
        profileInfo.setLayout(new BoxLayout(profileInfo, BoxLayout.Y_AXIS));
        profileInfo.setBackground(Color.WHITE);
        profileInfo.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel avatar = new JLabel("👤", SwingConstants.CENTER);
        avatar.setFont(new Font("Arial", Font.PLAIN, 90));

        JLabel nameLabel = new JLabel(username, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel courseLabel = new JLabel(course, SwingConstants.CENTER);
        JLabel uniLabel = new JLabel(university, SwingConstants.CENTER);

        profileInfo.add(avatar);
        profileInfo.add(Box.createVerticalStrut(15));
        profileInfo.add(nameLabel);
        profileInfo.add(Box.createVerticalStrut(8));
        profileInfo.add(courseLabel);
        profileInfo.add(uniLabel);

        // Budget + Logout
        JPanel bottomPanel = new JPanel(new BorderLayout(0, 20));
        bottomPanel.setOpaque(false);

        // Budget Settings
        JPanel budgetPanel = new JPanel();
        budgetPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        budgetPanel.setBackground(Color.WHITE);
        budgetPanel.setBorder(BorderFactory.createTitledBorder("Budget Settings"));

        budgetPanel.add(new JLabel("Monthly Budget (₱)"));
        budgetField = new JTextField("15000", 12);
        budgetPanel.add(budgetField);

        JButton saveBtn = new JButton("Save Budget");
        saveBtn.setBackground(new Color(0, 122, 255));
        saveBtn.setForeground(Color.WHITE);
        budgetPanel.add(saveBtn);

        saveBtn.addActionListener(e -> saveBudget());

        // Logout Button
        JButton logoutBtn = new JButton("🚪 Logout");
        logoutBtn.setBackground(new Color(220, 20, 60));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 14));

        logoutBtn.addActionListener(e -> logout());

        bottomPanel.add(budgetPanel, BorderLayout.CENTER);
        bottomPanel.add(logoutBtn, BorderLayout.SOUTH);

        add(profileInfo, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void saveBudget() {
        try {
            double newBudget = Double.parseDouble(budgetField.getText().trim());
            if (dashboardPanel != null) {
                dashboardPanel.setMonthlyBudget(newBudget);
            }
            JOptionPane.showMessageDialog(this, "Budget updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            SwingUtilities.getWindowAncestor(this).dispose();
            new login.LoginPage();
        }
    }
}