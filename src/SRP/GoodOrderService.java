package SRP;

public class GoodOrderService {

    private final OrderRepository repo;
    private final EmailService emailService;
    private final InventoryService inventoryService;
    private final OrderValidator validator;

    public void placeOrder(Order order) {
        validator.validate(order);
        repo.save(order);
        inventoryService.updateStock(order);
        emailService.sendOrderConfirmation(order.getUser());
    }
}
