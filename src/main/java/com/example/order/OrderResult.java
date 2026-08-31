package com.example.order;

import java.math.BigDecimal;

public record OrderResult(BigDecimal total, Priority priority) {
}
