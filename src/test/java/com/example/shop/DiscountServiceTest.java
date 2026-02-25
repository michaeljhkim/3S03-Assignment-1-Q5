package com.example.shop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;

public class DiscountServiceTest {

    private final DiscountService service = new DiscountService();

    @Test
    public void applyDiscount_NullOrBlank_ReturnsOriginalSubtotal() {
        assertEquals(100.0, service.applyDiscount(100.0, null), 0.001);
        assertEquals(100.0, service.applyDiscount(100.0, ""), 0.001);
        assertEquals(100.0, service.applyDiscount(100.0, "   "), 0.001);
    }

    @Test
    public void applyDiscount_ValidCodes_AppliesCorrectPercentage() {
        // 10% off
        assertEquals(90.0, service.applyDiscount(100.0, "STUDENT10"), 0.001);
        // Case sensitivity check
        assertEquals(90.0, service.applyDiscount(100.0, "student10"), 0.001);
        // 30% off
        assertEquals(70.0, service.applyDiscount(100.0, "BLACKFRIDAY"), 0.001);
    }

    @Test
    public void applyDiscount_InvalidCode_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> 
            service.applyDiscount(100.0, "INVALID"));
    }

    @Test
    public void applyDiscount_UnknownCode_ReturnsOriginalSubtotal() {
        assertEquals(100.0, service.applyDiscount(100.0, "WINTER25"), 0.001);
    }
}