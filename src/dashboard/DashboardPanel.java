package dashboard;

import expensemanager.ExpenseManager;
import expense.Expense;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel {

    private JLabel balanceLabel, weeklyLabel, monthlyBudgetLabel;
    private JPanel recentPanel;
    private double monthlyBudget = 15000;

    public DashboardPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(new Color(245, 245, 250));

        // Top Cards
        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 0));
        balanceLabel = createStyledLabel("Current Balance", "₱0", new Color(0, 122, 255));
        weeklyLabel = createStyledLabel("Weekly Expenses", "₱0", new Color(255, 140, 0));
        monthlyBudgetLabel = createStyledLabel("Monthly Budget", "₱15,000", new Color(46, 125, 50));

        cards.add(balanceLabel);
        cards.add(weeklyLabel);
        cards.add(monthlyBudgetLabel);

        // Recent Expenses Section
        recentPanel = new JPanel();
        recentPanel.setLayout(new BoxLayout(recentPanel, BoxLayout.Y_AXIS));
        recentPanel.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(recentPanel);
        scroll.setBorder(BorderFactory.createTitledBorder("Recent Expenses"));

        add(cards, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        refresh();
    }

    private JLabel createStyledLabel(String title, String value, Color color) {
        JLabel label = new JLabel("<html><b>" + title + "</b><br><font size='6'>" + value + "</font></html>");
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        label.setBackground(Color.WHITE);
        label.setOpaque(true);
        return label;
    }

    public void refresh() {
        ExpenseManager manager = ExpenseManager.getInstance();
        double totalSpent = manager.getTotalSpent();
        double weeklySpent = totalSpent;

        balanceLabel.setText("<html><b>Current Balance</b><br><font size='6'>₱" + String.format("%.0f", totalSpent) + "</font></html>");
        weeklyLabel.setText("<html><b>Weekly Expenses</b><br><font size='6'>₱" + String.format("%.0f", weeklySpent) + "</font></html>");
        monthlyBudgetLabel.setText("<html><b>Monthly Budget</b><br><font size='6'>₱" + String.format("%.0f", monthlyBudget) + "</font></html>");

        // Recent Expenses
        recentPanel.removeAll();
        List<Expense> expenses = manager.getAllExpenses();

        if (expenses.isEmpty()) {
            recentPanel.add(new JLabel("   No expenses yet. Add some from Expenses tab."));
        } else {
            for (Expense e : expenses) {
                JPanel item = createExpenseItem(e);
                recentPanel.add(item);
                recentPanel.add(Box.createVerticalStrut(8));
            }
        }

        recentPanel.revalidate();
        recentPanel.repaint();
    }

    private JPanel createExpenseItem(Expense e) {
        JPanel item = new JPanel(new BorderLayout(10, 5));
        item.setBackground(new Color(250, 250, 250));
        item.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        left.add(new JLabel(e.getTitle()));
        left.add(new JLabel(e.getCategory()));

        JPanel right = new JPanel(new BorderLayout());
        right.setOpaque(false);
        right.add(new JLabel("₱" + e.getAmount()), BorderLayout.NORTH);
        right.add(new JLabel(e.getDate()), BorderLayout.SOUTH);

        item.add(left, BorderLayout.WEST);
        item.add(right, BorderLayout.EAST);

        return item;
    }

    public void setMonthlyBudget(double newBudget) {
        this.monthlyBudget = newBudget;
        refresh();
    }
}