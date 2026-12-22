package in.samarth_prototypeBean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main1 {
    public static void main(String[] args){
        ApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);

        // here OrderService will be built with the prototype scope
        // Bean won't be created if i don't make the object
        orderClass order = context.getBean(orderClass.class);
        orderClass order1 = context.getBean(orderClass.class);

        // Both the object and the class A all gonna have their individual projects

        // Bean has been created --> go printed 3 times !
        // for order, order1, class A having the dependency

    }
}
