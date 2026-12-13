package com.srivathsav.expense;

import com.srivathsav.expense.model.Expense;

import com.srivathsav.expense.service.ExpenseService;
import com.srivathsav.expense.service.NotificationService;
import com.srivathsav.expense.service.SmsNotificationService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        NotificationService notificationService=new SmsNotificationService();
        ExpenseService expenseService=new ExpenseService(notificationService);

        Expense expense = new Expense(1, "Lunch", new BigDecimal("15.50"), "Food", LocalDate.of(2026, 12, 12));
        expenseService.addExpense(expense);
        System.out.println("Expenses recorded: "+ expenseService.getAll().size());


    }
}
