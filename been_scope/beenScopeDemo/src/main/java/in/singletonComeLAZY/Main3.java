package in.singletonComeLAZY;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main3 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);

        // even if I have created order service with the singleton scope
        //Bean won't be formed until I create an object

        orderService order = context.getBean(orderService.class);

    }
}
