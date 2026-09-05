import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import dao.ExpenseDAO;
import model.Expense;

public class main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExpenseDAO dao = new ExpenseDAO();

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter amount: ");
                        double amount = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("Enter category: ");
                        String category = scanner.nextLine();

                        System.out.print("Enter description: ");
                        String description = scanner.nextLine();

                        Expense expense = new Expense(
                            amount,
                            category,
                            description,
                            LocalDate.now()
                        );

                        dao.addExpense(expense);

                        System.out.println("Expense added successfully!");
                        break;

                    case 2:
                        List<Expense> expenses = dao.getAllExpenses();

                        System.out.println();
                        System.out.println("----- All Expenses -----");

                        if (expenses.isEmpty()) {
                            System.out.println("No expenses found.");
                        } else {
                            for (Expense exp : expenses) {

                                System.out.println(
                                    "ID: " + exp.getId()
                                    + " | Amount: ₹" + exp.getAmount()
                                    + " | Category: " + exp.getCategory()
                                    + " | Description: " + exp.getDescription()
                                    + " | Date: " + exp.getExpenseDate()
                                );
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter expense ID to delete: ");
                        int id = scanner.nextInt();

                        boolean deleted = dao.deleteExpense(id);

                        if (deleted) {
                            System.out.println("Expense deleted successfully!");
                        } else {
                            System.out.println("Expense ID not found.");
                        }
                        break;

                    case 4:
                        running = false;
                        System.out.println("Thank you for using Expense Tracker!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (Exception e) {

                System.out.println("Operation failed.");
                e.printStackTrace();
            }
        }

        scanner.close();
    }
}