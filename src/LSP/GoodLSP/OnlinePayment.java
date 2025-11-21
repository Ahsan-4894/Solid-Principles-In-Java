package LSP.GoodLSP;

class OnlinePayment implements PaymentMethod {
    @Override
    public void process(double amount) {
        System.out.println("Paid online: " + amount);
    }
}
