package ir.maktabsharif147.spring;

import ir.maktabsharif147.spring.services.AccountServiceLooseCoupling;
import ir.maktabsharif147.spring.services.AccountServiceTightCoupling;
import ir.maktabsharif147.spring.services.EmailService;
import ir.maktabsharif147.spring.services.SmsService;

public class Application {

    static void main() {
        AccountServiceTightCoupling tightCoupling = new AccountServiceTightCoupling();
        tightCoupling.deposit();


        AccountServiceLooseCoupling firstLooseCoupling = new AccountServiceLooseCoupling(
                new SmsService()
        );
        AccountServiceLooseCoupling secondLooseCoupling = new AccountServiceLooseCoupling(
                new EmailService()
        );

        AccountServiceLooseCoupling forTest = new AccountServiceLooseCoupling(
                message -> System.out.println("OK")
        );
    }

}
