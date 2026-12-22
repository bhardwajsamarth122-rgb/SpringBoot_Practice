package in.samarth;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class orderService implements ApplicationContextAware, BeanNameAware {

    paymentService paymentService;

    public orderService(paymentService paymentService) {
        // System.out.println("orderService bean is now ok to use");
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order Placed");
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext)
            throws BeansException {
        System.out.println("Type of the annotation is : " + applicationContext);
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is : "+ name);
    }
}
