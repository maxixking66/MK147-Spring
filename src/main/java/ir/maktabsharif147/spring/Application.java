package ir.maktabsharif147.spring;

import ir.maktabsharif147.spring.services.AccountService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application {

    static void main() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");

        AccountService accountService = applicationContext.getBean(AccountService.class);
        accountService.deposit();
    }

}
