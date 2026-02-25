package com.example.shop;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class PaymentValidatorTest {
    private final PaymentValidator validator = new PaymentValidator();

    @Test
    public void isPaymentMethodValid_StandardMethods_ReturnsTrue() {
        assertTrue(validator.isPaymentMethodValid("card"));
        assertTrue(validator.isPaymentMethodValid("CARD")); // Case insensitive
        assertTrue(validator.isPaymentMethodValid("paypal"));
    }

    @Test
    public void isPaymentMethodValid_CryptoOrNull_ReturnsFalse() {
        assertFalse(validator.isPaymentMethodValid("crypto"));
        assertFalse(validator.isPaymentMethodValid(null));
    }

    @Test
    public void isPaymentMethodValid_UnknownMethod_ThrowsException() {
        assertThrows(UnsupportedOperationException.class, () -> 
            validator.isPaymentMethodValid("bank_transfer"));
    }
}
