package ir.maktabsharif147.spring.services;

public class AccountServiceTightCoupling {

    private final SmsService smsService = new SmsService();

    public void deposit() {
        System.out.println("Deposit completed!!!");
        smsService.send("---Deposit completed");
    }

}
