package in.samarth;

public class PaymentService {

    private String type;
    private int noOfCount;

    public PaymentService(String type, int noOfCount) {
        this.type = type;
        this.noOfCount = noOfCount;
        System.out.println("PaymentService bean has been created");
    }

    public void pay(){
        System.out.println("payment Done :: Type -> " +type+ " :: No. of attempt -> " + noOfCount );
    }
}
