package in.samarth.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("upi")
public class upiPayment implements paymentService{

    @Override
    public void pay(){
        System.out.println("payment by upi-card");
    }

}
