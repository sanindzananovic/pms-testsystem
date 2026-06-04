package com.example.pms.notification;

public class EmailNotificationService {

    public void send(String to, String subject, String body) {
        System.out.println("=== E-MAIL ===");
        System.out.println("An:      " + to);
        System.out.println("Betreff: " + subject);
        System.out.println("Inhalt:  " + body);
        System.out.println("==============");
    }
}
