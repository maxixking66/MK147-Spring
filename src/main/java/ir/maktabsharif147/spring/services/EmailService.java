package ir.maktabsharif147.spring.services;

import org.springframework.stereotype.Component;

@Component
public class EmailService implements NotificationService {

    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
