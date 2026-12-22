package in.samarth.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("cp")
public class cardPayment implements paymentService{

    @Override
    public void pay(){
        System.out.println("payment is done by the card payment");
    }
}
