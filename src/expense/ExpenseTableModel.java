package expense;

import expensemanager.ExpenseManager;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ExpenseTableModel extends AbstractTableModel {
    private final String[] columns = {"ID", "Date", "Title", "Category", "Amount", "Actions"};
    private List<Expense> expenses;

    public ExpenseTableModel() {
        refresh();
    }

    public void refresh() {
        expenses = ExpenseManager.getInstance().getAllExpenses();
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() { return expenses.size(); }

    @Override
    public int getColumnCount() { return columns.length; }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int row, int col) {
        Expense e = expenses.get(row);
        switch (col) {
            case 0: return e.getId();
            case 1: return e.getDate();
            case 2: return e.getTitle();
            case 3: return e.getCategory();
            case 4: return "₱" + String.format("%.0f", e.getAmount());
            case 5: return "Edit/Delete";
            default: return "";
        }
    }
}