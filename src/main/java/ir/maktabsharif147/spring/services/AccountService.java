package ir.maktabsharif147.spring.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AccountService {

    private NotificationService notificationService;

    @Autowired
    @Qualifier("emailService")
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void deposit() {
        System.out.println("Deposit completed!!!");
        notificationService.send("---Deposit completed");
    }
}
