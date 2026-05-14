package expense;

public class Expense {
    private static int nextId = 1;
    private int id;
    private String title;
    private String category;
    private double amount;
    private String date;

    public Expense(String title, String category, double amount, String date) {
        this.id = nextId++;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }


    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}