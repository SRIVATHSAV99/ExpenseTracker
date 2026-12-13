package com.srivathsav.expense.service;

import java.util.ArrayList;
import java.util.List;
import com.srivathsav.expense.model.Expense;

public class ExpenseService {
    private final List<Expense> expenses = new ArrayList<>();
    private final NotificationService notificationService;

    public ExpenseService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void addExpense(Expense expense){
        expenses.add(expense);
        notificationService.sendNotification("Expense added");

    }
    
    public List<Expense> getAll(){
        return new ArrayList<>(expenses);
    }
}
