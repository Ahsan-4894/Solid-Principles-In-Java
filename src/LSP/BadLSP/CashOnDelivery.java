package LSP.BadLSP;

public class CashOnDelivery extends Payment {
    @Override
    public void pay(double amount) {
        throw new UnsupportedOperationException("COD payment cannot be paid directly!");
    }
}
//Problem:
//CashOnDeliveryPayment IS-A Payment, but when you substitute it, it throws an exception.