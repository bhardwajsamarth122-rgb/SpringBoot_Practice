package in.samarth;

import in.samarth.payment.paymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class orderService {
    paymentService payment;
    @Autowired
    public orderService(@Qualifier("upi") paymentService payment) {
        this.payment = payment;
    }

    public void placeOrder(){
        System.out.println("order is placed");
        payment.pay();
    }
}
