package com.restaurant.endpoint.rest;

import com.restaurant.model.DishOrder;
import com.restaurant.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class OrderRest {
    private Long id;
    private String reference;
    private LocalDateTime dateCreated;

}
