package com.srivathsav.expense.service;

public class EmailNotificationService implements NotificationService{

    @Override
    public void sendNotification(String message) {
        System.out.println("Email notification: " + message);
    }
}
