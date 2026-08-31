package com.example.order;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderValidatorTest {

    private final OrderValidator validator = new OrderValidator();

    @Test
    void rejectsNullOrderWithBusinessException() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate(null));
    }

    @Test
    void rejectsEmptyOrder() {
        Order order = new Order("user@example.com", CustomerType.REGULAR,
                ShippingType.STANDARD, List.of());
        assertThrows(IllegalArgumentException.class, () -> validator.validate(order));
    }

    @Test
    void rejectsZeroQuantity() {
        Order order = validOrder(new OrderItem("Mouse", 0, new BigDecimal("20.00")));
        assertThrows(IllegalArgumentException.class, () -> validator.validate(order));
    }

    @Test
    void rejectsNegativePrice() {
        Order order = validOrder(new OrderItem("Mouse", 1, new BigDecimal("-1.00")));
        assertThrows(IllegalArgumentException.class, () -> validator.validate(order));
    }

    @Test
    void rejectsMalformedEmail() {
        Order order = new Order("@mail.com", CustomerType.REGULAR,
                ShippingType.STANDARD,
                List.of(new OrderItem("Mouse", 1, new BigDecimal("20.00"))));
        assertThrows(IllegalArgumentException.class, () -> validator.validate(order));
    }

    @Test
    void acceptsValidOrder() {
        assertDoesNotThrow(() -> validator.validate(
                validOrder(new OrderItem("Mouse", 1, new BigDecimal("20.00")))));
    }

    private static Order validOrder(OrderItem item) {
        return new Order("user@example.com", CustomerType.REGULAR,
                ShippingType.STANDARD, List.of(item));
    }
}
