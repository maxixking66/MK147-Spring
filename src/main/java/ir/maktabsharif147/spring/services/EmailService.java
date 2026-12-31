package ir.maktabsharif147.spring.services;

//@Component
public class EmailService implements NotificationService {

    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
