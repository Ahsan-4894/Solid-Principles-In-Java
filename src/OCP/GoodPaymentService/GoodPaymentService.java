package OCP.GoodPaymentService;

public class GoodPaymentService {
    private final PaymentProcessor processor;
    public GoodPaymentService(PaymentProcessor processor) {
        this.processor = processor;
    }
}
