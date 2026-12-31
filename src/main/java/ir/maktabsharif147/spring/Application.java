package ir.maktabsharif147.spring;

import ir.maktabsharif147.spring.services.SmsService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application {

    static void main() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");
        SmsService smsService = applicationContext.getBean(SmsService.class);
        smsService.send("custom message");
    }

}
