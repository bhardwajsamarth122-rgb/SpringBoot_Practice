package in.CircularDependSolvedWithLAZY;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main4 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);

        orderService order = context.getBean(orderService.class);
        order.placeOrder();
    }
}
