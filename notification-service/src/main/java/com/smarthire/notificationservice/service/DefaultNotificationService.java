package com.smarthire.notificationservice.service;


public class DefaultNotificationService implements NotificationService{
    @Override
    public void send(String message) {
        System.out.println(message);
    }
}
