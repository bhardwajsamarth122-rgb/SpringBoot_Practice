package in.CircularDependSolvedWithLAZY;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy // jab tak bola na jaaye tab tak na hi bane to accha hai

public class paymentService {
    orderService orderService;

    public paymentService(orderService orderService) {
        this.orderService = orderService;
    }

    public void pay(){
        System.out.println("Order payment has been made");
        orderService.getDetails();
    }
}
