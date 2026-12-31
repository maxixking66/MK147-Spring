package ir.maktabsharif147.spring;

import ir.maktabsharif147.spring.services.AccountService;
import ir.maktabsharif147.spring.services.NotificationService;
import ir.maktabsharif147.spring.services.SmsService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    static void main() {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("ir.maktabsharif147.spring");
        AccountService accountService = applicationContext.getBean(AccountService.class);
        accountService.deposit();

        NotificationService emailService = applicationContext.getBean("emailService", NotificationService.class);
        NotificationService smsService = (NotificationService) applicationContext.getBean(SmsService.BEAN_NAME);
        System.out.println(smsService instanceof SmsService);
    }

}
