import java.util.List;

import dao.ExpenseDAO;
import model.Expense;

public class main {

    public static void main(String[] args) {

        try {

            ExpenseDAO dao = new ExpenseDAO();

            List<Expense> expenses = dao.getAllExpenses();

            System.out.println("----- All Expenses -----");

            for (Expense expense : expenses) {

                System.out.println(
                    "ID: " + expense.getId()
                    + " | Amount: ₹" + expense.getAmount()
                    + " | Category: " + expense.getCategory()
                    + " | Description: " + expense.getDescription()
                    + " | Date: " + expense.getExpenseDate()
                );
            }

        } catch (Exception e) {

            System.out.println("Failed to fetch expenses.");
            e.printStackTrace();
        }
    }
}