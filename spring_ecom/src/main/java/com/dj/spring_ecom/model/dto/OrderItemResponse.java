package com.dj.spring_ecom.model.dto;
import java.math.BigDecimal;


public record OrderItemResponse(
        String productName,
        int quantity,
        BigDecimal totalPrice
) {}
