package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Expense;
import util.DatabaseConnection;

public class ExpenseDAO {

    public void addExpense(Expense expense) throws SQLException {

        String sql = "INSERT INTO EXPENSE (AMMOUNT, CATEGORY, DESCRIPTION, EXPENSE_DATE) VALUES (?, ?, ?, ?)";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setDouble(1, expense.getAmount());
            statement.setString(2, expense.getCategory());
            statement.setString(3, expense.getDescription());
            statement.setDate(4, java.sql.Date.valueOf(expense.getExpenseDate()));

            statement.executeUpdate();
        }
    }

    public List<Expense> getAllExpenses() throws SQLException {

        String sql = "SELECT * FROM EXPENSE";

        List<Expense> expenses = new ArrayList<>();

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                int id = resultSet.getInt("ID");
                double amount = resultSet.getDouble("AMMOUNT");
                String category = resultSet.getString("CATEGORY");
                String description = resultSet.getString("DESCRIPTION");

                java.time.LocalDate expenseDate =
                        resultSet.getDate("EXPENSE_DATE").toLocalDate();

                Expense expense = new Expense(
                    id,
                    amount,
                    category,
                    description,
                    expenseDate
                );

                expenses.add(expense);
            }
        }

        return expenses;
    }
   public boolean deleteExpense(int id) throws SQLException {

    String sql = "DELETE FROM EXPENSE WHERE ID = ?";

    try (
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)
    ) {

        statement.setInt(1, id);

        int rowsAffected = statement.executeUpdate();

        return rowsAffected > 0;
    }
    }
    public boolean updateExpense(
        int id,
        double amount,
        String category,
        String description) throws SQLException {

     String sql = "UPDATE EXPENSE SET AMMOUNT = ?, CATEGORY = ?, DESCRIPTION = ? WHERE ID = ?";

    try (
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)
    ) {

        statement.setDouble(1, amount);
        statement.setString(2, category);
        statement.setString(3, description);
        statement.setInt(4, id);

        int rowsAffected = statement.executeUpdate();

        return rowsAffected > 0;
     }
    }
}