package expensemanager;

import expense.Expense;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private static ExpenseManager instance;
    private List<Expense> expenses = new ArrayList<>();

    private ExpenseManager() {}

    public static ExpenseManager getInstance() {
        if (instance == null) instance = new ExpenseManager();
        return instance;
    }

    public void addExpense(Expense e) { expenses.add(e); }

    public void updateExpense(int id, String title, String category, double amount, String date) {
        for (Expense e : expenses) {
            if (e.getId() == id) {
                e.setTitle(title);
                e.setCategory(category);
                e.setAmount(amount);
                e.setDate(date);
                return;
            }
        }
    }

    public void deleteExpense(int id) {
        expenses.removeIf(e -> e.getId() == id);
    }

    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }

    public double getTotalSpent() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }
}