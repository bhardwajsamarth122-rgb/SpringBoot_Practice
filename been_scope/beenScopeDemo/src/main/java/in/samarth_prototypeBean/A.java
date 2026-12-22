package in.samarth_prototypeBean;

import org.springframework.stereotype.Component;

@Component
public class A {
    orderClass order;

    public A (orderClass order){
        this.order = order;
    }
}
