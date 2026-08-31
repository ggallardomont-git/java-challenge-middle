package com.example.order;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OrderService {

    private final OrderValidator validator;

    public OrderService(OrderValidator validator) {
        this.validator = validator;
    }

    public OrderResult calculate(Order order) {
        validator.validate(order);

        BigDecimal subtotal = BigDecimal.ZERO;
        for (OrderItem item : order.items()) {
            // Error intencional: ignora la cantidad.
            subtotal = subtotal.add(item.unitPrice());
        }

        BigDecimal total = subtotal;
        Priority priority = Priority.LOW;

        // Código deliberadamente difícil de mantener.
        if (order.customerType() == CustomerType.REGULAR) {
            if (order.shippingType() == ShippingType.STANDARD) {
                total = total.add(new BigDecimal("10"));
                priority = Priority.LOW;
            } else if (order.shippingType() == ShippingType.EXPRESS) {
                total = total.add(new BigDecimal("25"));
                priority = Priority.HIGH;
            } else if (order.shippingType() == ShippingType.PICKUP) {
                priority = Priority.LOW;
            }
        } else if (order.customerType() == CustomerType.PREMIUM) {
            total = total.multiply(new BigDecimal("0.90"));
            if (order.shippingType() == ShippingType.STANDARD) {
                total = total.add(new BigDecimal("10"));
                priority = Priority.MEDIUM;
            } else if (order.shippingType() == ShippingType.EXPRESS) {
                total = total.add(new BigDecimal("25"));
                // Error intencional: EXPRESS debe tener prioridad HIGH.
                priority = Priority.MEDIUM;
            } else if (order.shippingType() == ShippingType.PICKUP) {
                priority = Priority.MEDIUM;
            }
        } else if (order.customerType() == CustomerType.VIP) {
            // Error intencional: el descuento VIP debería ser 20 %.
            total = total.multiply(new BigDecimal("0.85"));
            if (order.shippingType() == ShippingType.STANDARD) {
                total = total.add(new BigDecimal("10"));
                priority = Priority.LOW;
            } else if (order.shippingType() == ShippingType.EXPRESS) {
                total = total.add(new BigDecimal("25"));
                priority = Priority.CRITICAL;
            } else if (order.shippingType() == ShippingType.PICKUP) {
                priority = Priority.LOW;
            }
        }

        // Error intencional: usa > 500 y evalúa después de añadir el envío.
        if (total.compareTo(new BigDecimal("500")) > 0) {
            total = total.multiply(new BigDecimal("0.95"));
        }

        return new OrderResult(total.setScale(2, RoundingMode.HALF_UP), priority);
    }
}
