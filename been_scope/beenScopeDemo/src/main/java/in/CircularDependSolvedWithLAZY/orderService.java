package in.CircularDependSolvedWithLAZY;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class orderService {
    paymentService paymentService;

    /*
        -> using @Lazy here will all to resolve circular dependeny.
        -> paymentService ka proxy aa jayega and orderService ka object complete hoke IOC mein save ho jayega
        -> we are allowed to trigger placeorder and then finally jab ham pay() karenge original paymentService
        trigger hogi, jo ki orderService ki bean ko use karegi,  then  aage kaam chlta jayega
        -> finally original paymentService ki bean se orderService get attached, aur bas program flow carry onn.
    */
    public orderService(@Lazy paymentService paymentService){
        this.paymentService = paymentService;
    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order has been placed");

    }

    public void getDetails(){
        System.out.println("Order details has been fetched and saved");
    }
}
