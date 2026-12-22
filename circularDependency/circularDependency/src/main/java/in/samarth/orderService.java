package in.samarth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class orderService {
    @Autowired
    private paymentService payment;

//    public orderService(paymentService payment) {
//        this.payment = payment;
//    }

    public void placeOrder(){
        payment.pay();
        System.out.println("order placed");
    }


    public void getDetails(){
        System.out.println("Order details are been fetched and saved");
    }
}
