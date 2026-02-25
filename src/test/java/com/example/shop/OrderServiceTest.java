package com.example.shop;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class OrderServiceTest {
    private final OrderService service = new OrderService();

    @Test
    public void processOrder_ValidPayment_SetsStatusToPaidAndReturnsTotal() {
        Order order = new Order();
        order.addItem(new OrderItem("Gadget", 1, 100.0));
        
        // Subtotal 100 -> Student10 (90.0) -> Tax 20% of 90 (18.0) = 108.0
        double result = service.processOrder(order, "STUDENT10", "card");
        
        assertEquals(108.0, result, 0.001);
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    public void processOrder_InvalidPayment_SetsStatusToCancelledAndReturnsZero() {
        Order order = new Order();
        order.addItem(new OrderItem("Gadget", 1, 100.0));
        
        double result = service.processOrder(order, null, "crypto");
        
        assertEquals(0.0, result);
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }
}
