package in.samarth2;

public class OrderService {

    private PaymentService paymentService;

    public OrderService() {
        System.out.println("OrderService Bean has been created");
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
