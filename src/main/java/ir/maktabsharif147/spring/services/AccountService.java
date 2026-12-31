package ir.maktabsharif147.spring.services;

import org.springframework.stereotype.Component;

@Component
public class AccountService {

    private final NotificationService notificationService;

    public AccountService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void deposit() {
        System.out.println("Deposit completed!!!");
        notificationService.send("---Deposit completed");
    }
}
