package LSP.GoodLSP;

class CheckoutService {
    public void handle(PaymentMethod payment, double amount) {
        payment.process(amount);
    }
}

/*
CheckoutService checkout = new CheckoutService();

checkout.handle(new OnlinePayment(), 200); // OK
checkout.handle(new CashOnDelivery(), 200); // OK
*/