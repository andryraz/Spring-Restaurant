package com.restaurant.endpoint.rest;

import com.restaurant.model.Status;
import lombok.Data;

@Data
public class UpdateDishStatusRequest {
    private Status status;
}

