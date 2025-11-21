package DIP.GoodOrderService;

import OCP.GoodPaymentService.PaymentProcessor;

public class GoodOrderService {
    private final PaymentProcessor processor;
    public GoodOrderService(PaymentProcessor processor) {
        this.processor = processor;
    }
    public void checkout(Order order){
        processor.pay(order);
    }
}
