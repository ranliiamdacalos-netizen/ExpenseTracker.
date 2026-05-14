package expense;

import dashboard.DashboardPanel;
import expensemanager.ExpenseManager;
import javax.swing.*;
import java.awt.*;

public class ExpenseFormDialog extends JDialog {
    private JTextField titleField, amountField, dateField;
    private JComboBox<String> categoryCombo;
    private ExpensesPanel parentPanel;
    private DashboardPanel dashboard;
    private int editingId = -1;

    public ExpenseFormDialog(ExpensesPanel parent, DashboardPanel dashboard, int editId) {
        this.parentPanel = parent;
        this.dashboard = dashboard;
        this.editingId = editId;

        setTitle(editId == -1 ? "Add New Expense" : "Edit Expense");
        setSize(400, 450);
        setLocationRelativeTo(parent);
        setModal(true);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        titleField = new JTextField(20);
        amountField = new JTextField(20);
        dateField = new JTextField(20);
        dateField.setText("11/05/2026"); // default

        String[] categories = {"Food", "Transportation", "School", "Load/Data", "Dates", "Miscellaneous", "Savings"};
        categoryCombo = new JComboBox<>(categories);

        // Fill form if editing
        if (editId != -1) {
            loadExpenseData(editId);
        }

        int row = 0;
        addFormField(form, gbc, "Expense Title", titleField, row++);
        addFormField(form, gbc, "Amount (₱)", amountField, row++);
        addFormField(form, gbc, "Category", categoryCombo, row++);
        addFormField(form, gbc, "Date", dateField, row++);

        JPanel buttons = new JPanel();
        JButton saveBtn = new JButton("Save Expense");
        JButton cancelBtn = new JButton("Cancel");

        saveBtn.setBackground(new Color(0, 122, 255));
        saveBtn.setForeground(Color.WHITE);

        saveBtn.addActionListener(e -> saveExpense());
        cancelBtn.addActionListener(e -> dispose());

        buttons.add(saveBtn);
        buttons.add(cancelBtn);

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, JComponent field, int row) {
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void loadExpenseData(int id) {
        for (Expense e : ExpenseManager.getInstance().getAllExpenses()) {
            if (e.getId() == id) {
                titleField.setText(e.getTitle());
                amountField.setText(String.valueOf(e.getAmount()));
                categoryCombo.setSelectedItem(e.getCategory());
                dateField.setText(e.getDate());
                break;
            }
        }
    }

    private void saveExpense() {
        try {
            String title = titleField.getText().trim();
            String category = (String) categoryCombo.getSelectedItem();
            double amount = Double.parseDouble(amountField.getText().trim());
            String date = dateField.getText().trim();

            ExpenseManager manager = ExpenseManager.getInstance();

            if (editingId == -1) {
                // Add new
                Expense newExpense = new Expense(title, category, amount, date);
                manager.addExpense(newExpense);
            } else {
                // Update existing
                manager.updateExpense(editingId, title, category, amount, date);
            }

            if (parentPanel != null) parentPanel.refreshTable();
            if (dashboard != null) dashboard.refresh();

            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}