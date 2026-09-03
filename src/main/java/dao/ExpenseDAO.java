package dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;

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
}