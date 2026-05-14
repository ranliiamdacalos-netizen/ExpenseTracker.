package login;

import ExpenseTracker.MainFrame;
import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    private JTextField usernameField, universityField, courseField;
    private JPasswordField passwordField;
    private String loggedInUsername, loggedInUniversity, loggedInCourse;

    public LoginPage() {
        try {
            setTitle("Student Expense Tracker - Login");
            setSize(400, 550);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

            JLabel title = new JLabel("Student Expense Tracker", SwingConstants.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 20));
            title.setAlignmentX(Component.CENTER_ALIGNMENT);

            usernameField = new JTextField();        // ← Empty
            universityField = new JTextField();      // ← Empty
            courseField = new JTextField();          // ← Empty
            passwordField = new JPasswordField();

            JButton loginBtn = new JButton("Login");
            loginBtn.setBackground(new Color(0, 122, 255));
            loginBtn.setForeground(Color.WHITE);
            loginBtn.setFont(new Font("Arial", Font.BOLD, 14));

            panel.add(title);
            panel.add(Box.createVerticalStrut(30));
            panel.add(new JLabel("Username"));
            panel.add(usernameField);
            panel.add(new JLabel("University"));
            panel.add(universityField);
            panel.add(new JLabel("Course"));
            panel.add(courseField);
            panel.add(new JLabel("Password"));
            panel.add(passwordField);
            panel.add(Box.createVerticalStrut(20));
            panel.add(loginBtn);

            add(panel, BorderLayout.CENTER);
            loginBtn.addActionListener(e -> login());

            setVisible(true);
            System.out.println(" Login window opened successfully!");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void login() {
        loggedInUsername = usernameField.getText().trim();
        loggedInUniversity = universityField.getText().trim();
        loggedInCourse = courseField.getText().trim();

        if (loggedInUsername.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username cannot be empty!");
            return;
        }

        dispose();
        new MainFrame(loggedInUsername, loggedInUniversity, loggedInCourse);
    }
}