package ir.maktabsharif147.spring.services;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SmsService implements NotificationService {

    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}
