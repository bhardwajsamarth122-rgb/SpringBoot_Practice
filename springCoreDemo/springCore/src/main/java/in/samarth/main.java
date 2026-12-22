package in.samarth;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class main {

    public static void main(String[] args){
        ApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);
        // This is using the @Component annotation
        orderService order = context.getBean(orderService.class);
        order.placeOrder();

        // This is using only by using the @Bean annotation
        student st = context.getBean(student.class);
        st.getInfo();
    }

}
