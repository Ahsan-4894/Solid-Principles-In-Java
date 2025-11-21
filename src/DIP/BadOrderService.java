package DIP;

public class BadOrderService {
    private final StripePaymentProcessor stripe = new StripePaymentProcessor();

    public void checkout(Order order) {
        stripe.pay(order);
    }
}
