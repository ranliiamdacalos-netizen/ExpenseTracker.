package expense;

import dashboard.DashboardPanel;
import expensemanager.ExpenseManager;
import javax.swing.*;
import java.awt.*;

public class ExpensesPanel extends JPanel {

    private JTable table;
    private ExpenseTableModel model;
    private DashboardPanel dashboard;

    public ExpensesPanel(DashboardPanel dashboard) {
        this.dashboard = dashboard;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        model = new ExpenseTableModel();
        table = new JTable(model);
        table.setRowHeight(40);

        // Top Buttons
        JButton addBtn = new JButton("+ Add Expense");
        JButton editBtn = new JButton("✏ Edit Selected");
        JButton deleteBtn = new JButton("🗑 Delete Selected");

        styleButton(addBtn, new Color(0, 122, 255));
        styleButton(editBtn, new Color(255, 165, 0));
        styleButton(deleteBtn, new Color(220, 20, 60));

        addBtn.addActionListener(e -> new ExpenseFormDialog(this, dashboard, -1));
        editBtn.addActionListener(e -> editSelected());
        deleteBtn.addActionListener(e -> deleteSelected());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.add(addBtn);
        topPanel.add(editBtn);
        topPanel.add(deleteBtn);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
    }

    private void editSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an expense to edit!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) table.getValueAt(row, 0);
        new ExpenseFormDialog(this, dashboard, id);
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an expense to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this expense?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) table.getValueAt(row, 0);
            ExpenseManager.getInstance().deleteExpense(id);
            refreshTable();
        }
    }

    public void refreshTable() {
        model.refresh();
        if (dashboard != null) {
            dashboard.refresh();
        }
    }
}