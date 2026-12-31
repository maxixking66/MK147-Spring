package ir.maktabsharif147.spring.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AccountService {

    @Autowired
    private NotificationService s_s;

    public void deposit() {
        System.out.println("Deposit completed!!!");
        s_s.send("---Deposit completed");
    }
}
