package in.samarth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class paymentService {
    @Autowired
    private orderService order;

//    public paymentService(orderService orderService) {
//        this.order = orderService;
//    }

    public void pay(){
        System.out.println("payment done");
        order.getDetails();
    }
}
