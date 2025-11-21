package DIP.GoodOrderService;

public class GoodOrderServiceTest {
    @Test
    void testCheckout() {
        PaymentProcessor mockProcessor = mock(PaymentProcessor.class);
        OrderService service = new OrderService(mockProcessor);

        service.checkout(order);

        verify(mockProcessor).pay(order);
    }
}
