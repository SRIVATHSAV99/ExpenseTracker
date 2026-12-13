package com.srivathsav.expense.model;

public class Expense {
    private int id;
    private String name;
    private int amount;
    private String category;
    private String date;

    public Expense(int id, String name, int amount, String category, String date) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }
}
