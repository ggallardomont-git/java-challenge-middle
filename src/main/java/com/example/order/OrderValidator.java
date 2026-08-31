package com.example.order;

public class OrderValidator {

    public void validate(Order order) {
        // Error intencional: el orden de estas validaciones puede provocar NPE.
        if (order.items().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        // Error intencional: esta validación acepta correos inválidos como "@mail.com".
        if (order.customerEmail() == null || !order.customerEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        for (OrderItem item : order.items()) {
            // Error intencional: quantity == 0 debería ser inválido.
            if (item.quantity() < 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }
            // Falta validar precio negativo.
        }
    }
}
