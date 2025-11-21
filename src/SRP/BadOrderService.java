package SRP;

public class BadOrderService {
    public void placeOrder(Order order) {

        // 1. Validate Order
        if (order.getItems().isEmpty()) {
            throw new RuntimeException("Order is empty");
        }

        // 2. Save Order
        saveToDatabase(order);

        // 3. Send Email
        sendEmail(order.getUser().getEmail());

        // 4. Update Inventory
        for (Item item : order.getItems()) {
            item.setStock(item.getStock() - 1);
            updateItem(item);
        }
    }

    private void saveToDatabase(Order order) { ... }
    private void sendEmail(String email) { ... }
    private void updateItem(Item item) { ... }
}
