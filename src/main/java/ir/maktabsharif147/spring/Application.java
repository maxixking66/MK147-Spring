package ir.maktabsharif147.spring;

import ir.maktabsharif147.spring.services.NotificationService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application {

    static void main() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");

        NotificationService notificationService = applicationContext.getBean(NotificationService.class);
        notificationService.send("custom message");
    }

}
