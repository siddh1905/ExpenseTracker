import java.time.LocalDate;
import model.Expense;

public class main {
    public static void main(String[] args) {
               Expense expense = new Expense(
            1,
            250.50,
            "Food",
            "Lunch",
            LocalDate.now()
        );

        System.out.println("Expense ID: " + expense.getId());
        System.out.println("Amount: ₹" + expense.getAmount());
        System.out.println("Category: " + expense.getCategory());
        System.out.println("Description: " + expense.getDescription());
        System.out.println("Date: " + expense.getExpenseDate());
    }
}