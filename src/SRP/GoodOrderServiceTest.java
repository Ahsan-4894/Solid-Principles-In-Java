package SRP;

public class GoodOrderServiceTest {
    @Test
    void testPlaceOrder() {
        repo = mock(OrderRepository.class);
        email = mock(EmailService.class);
        inventory = mock(InventoryService.class);
        validator = mock(OrderValidator.class);

        OrderService service = new OrderService(repo, email, inventory, validator);

        service.placeOrder(order);

        verify(repo).save(order); // No email or DB calls!
    }
}
