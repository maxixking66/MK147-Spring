package ir.maktabsharif147.spring.services;

public class AccountServiceLooseCoupling {

    private final NotificationService notificationService;

    public AccountServiceLooseCoupling(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void deposit() {
        System.out.println("Deposit completed!!!");
        notificationService.send("---Deposit completed");
    }
}
