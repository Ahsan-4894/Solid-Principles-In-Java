package LSP.BadLSP;

public class CheckoutService {
    public void processPayment(Payment payment, double amount) {
        payment.pay(amount);
    }
}

/*
CheckoutService service = new CheckoutService();

Payment p1 = new Payment();
Payment p2 = new CashOnDeliveryPayment();

service.processPayment(p1, 200); // Works
service.processPayment(p2, 200); // BOOM — UnsupportedOperationException
*/