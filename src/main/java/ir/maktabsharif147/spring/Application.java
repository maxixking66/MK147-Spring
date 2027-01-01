package ir.maktabsharif147.spring;

import ir.maktabsharif147.spring.services.EmailService;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;

//@Configuration
//@ComponentScan

@SpringBootApplication(scanBasePackages = "ir.maktabsharif147")
@RestController
@RequestMapping("/api")
public class Application {

    static void main(String[] args) {

        ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
        EmailService emailService = context.getBean(EmailService.class);
        emailService.send("text");

//        ApplicationContext applicationContext =
//                new AnnotationConfigApplicationContext(Application.class);
//        AccountService accountService = applicationContext.getBean(AccountService.class);
//        accountService.deposit();

    }

    @Bean
    @Profile(value = {"dev", "qa"})
    public EmailService emailService() {
        return new EmailService();
    }

    @GetMapping("/time")
    public ResponseEntity<@NonNull Time> getCurrentTime() {
        return ResponseEntity.ok(new Time(ZonedDateTime.now()));
    }

    public record Time(ZonedDateTime current) {

    }
}
