package com.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderServiceTest {

    private OrderService service;

    @BeforeEach
    void setUp() {
        service = new OrderService(new OrderValidator());
    }

    @Test
    void regularStandardOrderUsesQuantityAndAddsShipping() {
        Order order = order(CustomerType.REGULAR, ShippingType.STANDARD,
                item("Keyboard", 2, "100.00"));

        OrderResult result = service.calculate(order);

        assertEquals(new BigDecimal("210.00"), result.total());
        assertEquals(Priority.LOW, result.priority());
    }

    @Test
    void premiumExpressOrderAppliesDiscountAndHighPriority() {
        Order order = order(CustomerType.PREMIUM, ShippingType.EXPRESS,
                item("Monitor", 1, "200.00"));

        OrderResult result = service.calculate(order);

        assertEquals(new BigDecimal("205.00"), result.total());
        assertEquals(Priority.HIGH, result.priority());
    }

    @Test
    void vipPickupOrderAppliesTwentyPercentDiscount() {
        Order order = order(CustomerType.VIP, ShippingType.PICKUP,
                item("Laptop", 1, "1000.00"));

        OrderResult result = service.calculate(order);

        // 1000 - 20 % = 800; adicional 5 % = 760.
        assertEquals(new BigDecimal("760.00"), result.total());
        assertEquals(Priority.LOW, result.priority());
    }

    @Test
    void additionalDiscountAppliesWhenSubtotalIsExactlyFiveHundred() {
        Order order = order(CustomerType.REGULAR, ShippingType.PICKUP,
                item("Tablet", 1, "500.00"));

        OrderResult result = service.calculate(order);

        assertEquals(new BigDecimal("475.00"), result.total());
    }

    @Test
    void vipExpressIsCritical() {
        Order order = order(CustomerType.VIP, ShippingType.EXPRESS,
                item("Phone", 1, "100.00"));

        assertEquals(Priority.CRITICAL, service.calculate(order).priority());
    }

    private static Order order(CustomerType customerType, ShippingType shippingType, OrderItem... items) {
        return new Order("candidate@example.com", customerType, shippingType, List.of(items));
    }

    private static OrderItem item(String name, int quantity, String unitPrice) {
        return new OrderItem(name, quantity, new BigDecimal(unitPrice));
    }
}
