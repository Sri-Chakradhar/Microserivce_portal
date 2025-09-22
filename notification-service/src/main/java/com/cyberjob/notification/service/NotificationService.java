package com.cyberjob.notification.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    
    public void sendNotification(Object message){
        System.out.println("Notification triggered: "+ message);
    }

    public void logNotification(Object message){
        System.out.println("Logging search notification: "+ message);
    }
}
