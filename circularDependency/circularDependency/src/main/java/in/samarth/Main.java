package in.samarth;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);

        /*
            circular dependency is removed by giving field dependency injection
            in both of the service classes
            basically constructor injection has been removed
        */
        
        orderService order = context.getBean(orderService.class);
        order.placeOrder();
    }
}