package OCP;

public class BadPaymentService {
    public void pay(String method) {
        if (method.equals("STRIPE")) {
            payWithStripe();
        } else if (method.equals("PAYPAL")) {
            payWithPaypal();
        } else if (method.equals("EASYPAISA")) {
            payWithEasyPaisa();
        } else {
            throw new RuntimeException("Unsupported payment method");
        }
    }
    private void payWithStripe() {}
    private void payWithPaypal() {}
    private void payWithEasyPaisa() {}
}
