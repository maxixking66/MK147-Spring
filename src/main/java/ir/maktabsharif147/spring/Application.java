package ir.maktabsharif147.spring;

import com.github.javafaker.Faker;
import ir.maktabsharif147.spring.services.AccountService;
import ir.maktabsharif147.spring.services.EmailService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class Application {

    static void main() {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(Application.class);
        AccountService accountService = applicationContext.getBean(AccountService.class);
        accountService.deposit();

    }

    @Bean
    public Faker faker() {
        return new Faker();
    }

    @Bean
    public EmailService emailService() {
        return new EmailService();
    }

}
