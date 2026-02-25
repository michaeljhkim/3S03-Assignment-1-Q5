package com.example.shop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;

public class OrderItemTest {

    @Test
    public void constructor_InvalidInputs_ThrowsException() {
        // Quantity must be positive (> 0)
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("Apple", 0, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("Apple", -1, 1.0));
        // Price cannot be negative
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("Apple", 1, -0.5));
    }

    @Test
    public void getTotalPrice_ReturnsCorrectCalculation() {
        OrderItem item = new OrderItem("Laptop", 2, 500.0);
        assertEquals(1000.0, item.getTotalPrice(), 0.001);
    }
}