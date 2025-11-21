package SRP;
public class BadOrderServiceTest {
    @Test
    void testPlaceOrder() {
        OrderService service = new OrderService();
        service.placeOrder(order);
        // Fails because DB + Email + Inventory calls trigger real dependencies
    }
}
