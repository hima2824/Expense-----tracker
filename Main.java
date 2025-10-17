import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your monthly budget: ₹");
        double budget = sc.nextDouble();
        sc.nextLine(); // consume newline

        ExpenseManager manager = new ExpenseManager(budget);

        boolean running = true;
        while (running) {
            System.out.println("\n====== EXPENSE TRACKER ======");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Category-wise Report");
            System.out.println("4. Monthly Summary");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            // Check input type before reading
            if (!sc.hasNextInt()) {
                System.out.println("❌ Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter amount: ₹");
                    double amount = sc.nextDouble();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter description: ");
                    String description = sc.nextLine();
                    manager.addExpense(category, amount, description);
                    break;

                case 2:
                    manager.viewExpenses();
                    break;

                case 3:
                    manager.categoryReport();
                    break;

                case 4:
                    manager.monthlySummary();
                    break;

                case 5:
                    System.out.println("Exiting... Data saved. 👋");
                    running = false;
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }

        // Close scanner at the end of the program only
        sc.close();
    }
}
