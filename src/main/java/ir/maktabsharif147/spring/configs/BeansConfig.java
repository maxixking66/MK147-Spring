package ir.maktabsharif147.spring.configs;

import com.github.javafaker.Faker;
import ir.maktabsharif147.spring.services.EmailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "ir.maktabsharif147.spring")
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
