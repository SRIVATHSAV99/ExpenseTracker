package com.srivathsav.expense.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {
    private final int id;
    private final String name;
    private final BigDecimal amount;
    private final String category;
    private final LocalDate date;

    public Expense(int id, String name, BigDecimal amount, String category, LocalDate date) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", amount=" + amount +
                ", category='" + category + '\'' +
                ", date=" + date +
                '}';
    }



}
