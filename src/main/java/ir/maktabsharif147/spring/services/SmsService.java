package ir.maktabsharif147.spring.services;

import org.springframework.stereotype.Component;

@Component(SmsService.BEAN_NAME)
public class SmsService implements NotificationService {

    public static final String BEAN_NAME = "s_s";

    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}
