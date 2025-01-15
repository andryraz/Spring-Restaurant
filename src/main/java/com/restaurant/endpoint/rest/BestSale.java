package com.restaurant.endpoint.rest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BestSale {
    private String dishName;
    private int totalQuantity;
    private BigDecimal totalAmount;
}
