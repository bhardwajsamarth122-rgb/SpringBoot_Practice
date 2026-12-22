package in.samarth_singletonBean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);

            // Bean get created even if i dont make the objects
//        orderService order = context.getBean(orderService.class);
//        orderService order1 = context.getBean(orderService.class);

        // print true because 1 bean is created for a single class and all the objects are referenced to it !

        //order.placeOrder();
    }
}