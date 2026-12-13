package com.srivathsav.expense;

import com.srivathsav.expense.model.Expense;

import com.srivathsav.expense.service.ExpenseService;
import com.srivathsav.expense.service.NotificationService;
import com.srivathsav.expense.service.SmsNotificationService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {
        NotificationService notificationService=new SmsNotificationService();
        ExpenseService expenseService=new ExpenseService(notificationService);

        Expense expense = new Expense(1, "Lunch", 15, "Food", "2026-12-12");
        expenseService.addExpense(expense);
        System.out.println("Expenses recorded: "+ expenseService.getAll().size());


    }
}
