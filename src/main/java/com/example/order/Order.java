package com.example.order;

import java.util.List;

public record Order(
        String customerEmail,
        CustomerType customerType,
        ShippingType shippingType,
        List<OrderItem> items) {
}
