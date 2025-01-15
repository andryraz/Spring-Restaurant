package com.restaurant.endpoint.rest;

import com.restaurant.model.Status;
import lombok.Data;

import java.util.List;

@Data
public class UpdateOrderRequest {
    private Status status;
    private List<OrderDishInput> dishes;
}
