import java.time.LocalDate;

import dao.ExpenseDAO;
import model.Expense;

public class main {

    public static void main(String[] args) {

        try {

            Expense expense = new Expense(
                250.50,
                "Food",
                "Dinner",
                LocalDate.now()
            );

            ExpenseDAO dao = new ExpenseDAO();

            dao.addExpense(expense);

            System.out.println("Expense added successfully!");

        } catch (Exception e) {

            System.out.println("Failed to add expense.");
            e.printStackTrace();

        }

    }

}