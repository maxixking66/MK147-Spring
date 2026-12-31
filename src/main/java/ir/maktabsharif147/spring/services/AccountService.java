package ir.maktabsharif147.spring.services;

import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AccountService {

    private final NotificationService notificationService;

    public AccountService(@Qualifier("emailService") NotificationService notificationService, Faker faker) {
        this.notificationService = notificationService;
    }

    public void deposit() {
        System.out.println("Deposit completed!!!");
        notificationService.send("---Deposit completed");
    }
}
