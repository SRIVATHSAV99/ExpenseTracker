package com.srivathsav.expense.service;

public class SmsNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: "+ message);
    }
}
