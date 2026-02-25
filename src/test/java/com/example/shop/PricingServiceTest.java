package com.example.shop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;

public class PricingServiceTest {
    private final PricingService service = new PricingService();

    @Test
    public void calculateSubtotal_SumsAllItems() {
        Order order = new Order();
        order.addItem(new OrderItem("A", 1, 10.0));
        order.addItem(new OrderItem("B", 2, 5.0)); // 10.0
        assertEquals(20.0, service.calculateSubtotal(order), 0.001);
    }

    @Test
    public void calculateTax_Branches() {
        // Positive subtotal (20%)
        assertEquals(20.0, service.calculateTax(100.0), 0.001);
        // Zero subtotal
        assertEquals(0.0, service.calculateTax(0.0), 0.001);
        // Negative subtotal
        assertThrows(IllegalArgumentException.class, () -> service.calculateTax(-1.0));
    }
}
