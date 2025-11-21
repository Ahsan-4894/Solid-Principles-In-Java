package LSP.GoodLSP;

class CashOnDelivery implements PaymentMethod {
    @Override
    public void process(double amount) {
        System.out.println("COD: payment handled at delivery, nothing to charge now.");
    }
}