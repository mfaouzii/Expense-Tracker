package com.example;

import java.time.LocalDate;
import java.util.List;

public class Day {

    private LocalDate date;
    private List<Expense> Expenses;

    public Day(){
    }

    public LocalDate getDate() {
        return date;
    }



    public List<Expense> getExpenses() {
        return Expenses;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setExpenses(List<Expense> expenses) {
        Expenses = expenses;
    }


    

    
    
}
