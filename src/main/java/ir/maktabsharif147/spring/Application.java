package ir.maktabsharif147.spring;

import ir.maktabsharif147.spring.configs.BeansConfig;
import ir.maktabsharif147.spring.services.AccountService;
import ir.maktabsharif147.spring.services.EmailService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    static void main() {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(BeansConfig.class);
        AccountService accountService = applicationContext.getBean(AccountService.class);
        accountService.deposit();

        applicationContext.getBean(EmailService.class);
    }

}
