package com.example;

import java.time.LocalDate;

public class Expense {
    private int id;
    private double amount;
    private String description;


    public int getId() {
        return id;
    }
    public double getAmount() {
        return amount;
    }
    public String getDescription() {
        return description;
    }

    public void setId(int idCounter) {
        this.id = idCounter;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    

    
    
}
