package com.example.shop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;

public class OrderTest {
    @Test
    public void addItem_WhenOrderIsCreated_Succeeds() {
        Order order = new Order();
        order.addItem(new OrderItem("Bread", 1, 2.0));
        assertEquals(1, order.getItems().size());
    }

    @Test
    public void addItem_WhenOrderNotCreated_ThrowsIllegalStateException() {
        Order order = new Order();
        order.setStatus(OrderStatus.PAID);
        assertThrows(IllegalStateException.class, () -> order.addItem(new OrderItem("Milk", 1, 3.0)));
        
        order.setStatus(OrderStatus.CANCELLED);
        assertThrows(IllegalStateException.class, () -> order.addItem(new OrderItem("Milk", 1, 3.0)));
    }
}
