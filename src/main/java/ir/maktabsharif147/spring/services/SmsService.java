package ir.maktabsharif147.spring.services;

import org.springframework.stereotype.Service;

//@Component(SmsService.BEAN_NAME)
@Service
public class SmsService implements NotificationService {

    public static final String BEAN_NAME = "s_s";

    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}
