package model;

import java.time.LocalDate;

public class Expense {
        private int id;
    private double amount;
    private String category;
    private String description;
    private LocalDate expenseDate;



    public Expense(double amount, String category, String description, LocalDate expenseDate) {
    this.amount = amount;
    this.category = category;
    this.description = description;
    this.expenseDate = expenseDate;
    }

    public Expense(int id, double amount, String category,
               String description, LocalDate expenseDate) {
    this.id = id;
    this.amount = amount;
    this.category = category;
    this.description = description;
    this.expenseDate = expenseDate;
    }
    
    public int getId() {
    return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

}
