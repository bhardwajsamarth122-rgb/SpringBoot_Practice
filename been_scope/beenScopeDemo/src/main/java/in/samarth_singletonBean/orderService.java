package in.samarth_singletonBean;

import org.springframework.stereotype.Component;

@Component
public class orderService {

    public orderService(){
        System.out.println("Bean is been created");
    }

    public void placeOrder(){
        System.out.println(("order has been placed"));
    }
}
