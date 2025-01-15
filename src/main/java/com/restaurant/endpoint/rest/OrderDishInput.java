package com.restaurant.endpoint.rest;

import lombok.Data;

@Data
public class OrderDishInput {
    private Long dishId;
    private double quantity;
}