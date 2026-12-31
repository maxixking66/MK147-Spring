package ir.maktabsharif147.spring.configs;

import com.github.javafaker.Faker;
import ir.maktabsharif147.spring.services.EmailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    @Bean
    public Faker faker() {
        return new Faker();
    }

    @Bean
    public EmailService emailService() {
        return new EmailService();
    }

}
