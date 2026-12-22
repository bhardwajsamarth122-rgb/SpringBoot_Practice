package in.samarth_prototypeBean;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class orderClass {

    public orderClass(){
        System.out.println("Bean is been created");
    }

    public void placeOrder(){
        System.out.println(("order has been placed"));
    }
}
