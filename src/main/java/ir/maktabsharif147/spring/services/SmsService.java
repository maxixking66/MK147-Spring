package ir.maktabsharif147.spring.services;

public class SmsService implements NotificationService {

    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}
