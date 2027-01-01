package ir.maktabsharif147.spring.services;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AccountService {

    private final NotificationService notificationService;

    public AccountService(@Qualifier(SmsService.BEAN_NAME) NotificationService notificationService) {
        this.notificationService = notificationService;
        System.out.println("in constructor");
    }

    public void deposit() {
        System.out.println("Deposit completed!!!");
        notificationService.send("---Deposit completed");
    }

    @PostConstruct
    public void init() {
        System.out.println("in init method");
    }
}
