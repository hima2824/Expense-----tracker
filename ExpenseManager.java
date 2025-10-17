import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ExpenseManager {
    private List<Expense> expenses;
    private double monthlyBudget;
    private static final String FILE_NAME = "data.txt";

    public ExpenseManager(double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
        this.expenses = new ArrayList<>();
        loadExpenses();
    }

    // Add new expense
    public void addExpense(String category, double amount, String description) {
        Expense expense = new Expense(category, amount, description, LocalDate.now());
        expenses.add(expense);
        saveExpenses();
        System.out.println("✅ Expense added successfully!");
        checkBudgetAlert();
    }

    // View all expenses
    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        System.out.println("\n--- All Expenses ---");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    // Category-wise report
    public void categoryReport() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses to show.");
            return;
        }

        Map<String, Double> categoryTotal = new HashMap<>();
        for (Expense e : expenses) {
            categoryTotal.put(e.getCategory(), categoryTotal.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("\n--- Category-wise Report ---");
        for (String cat : categoryTotal.keySet()) {
            System.out.printf("%s: ₹%.2f%n", cat, categoryTotal.get(cat));
        }
    }

    // Monthly summary
    public void monthlySummary() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        System.out.println("\n--- Monthly Summary ---");
        System.out.printf("Total spent: ₹%.2f%n", total);
        System.out.printf("Remaining budget: ₹%.2f%n", monthlyBudget - total);
    }

    // Budget alert
    private void checkBudgetAlert() {
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        if (total > monthlyBudget) {
            System.out.println("⚠️ ALERT: You have exceeded your monthly budget!");
        } else if (total > monthlyBudget * 0.8) {
            System.out.println("⚠️ Warning: You have spent over 80% of your budget!");
        }
    }

    // Save expenses to file
    private void saveExpenses() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            for (Expense e : expenses) {
                writer.write(e.getDate().format(fmt) + "," + e.getCategory() + "," + e.getAmount() + "," + e.getDescription());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    // Load expenses from file
    private void loadExpenses() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    LocalDate date = LocalDate.parse(parts[0], fmt);
                    String category = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    String description = parts[3];
                    expenses.add(new Expense(category, amount, description, date));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
    }
}
