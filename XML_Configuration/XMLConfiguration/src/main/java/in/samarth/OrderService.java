package in.samarth;

public class OrderService {
    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderServiceBean has been Created");
    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order has been placed");
    }
}
