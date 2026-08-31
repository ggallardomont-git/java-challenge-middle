package com.example.order;

import java.math.BigDecimal;

public record OrderItem(String name, int quantity, BigDecimal unitPrice) {
}
