package com.restaurant.model;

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
public class Order {
    private Long id;
    private String reference;
    private List<DishOrder> dishOrders = new ArrayList<>();
    private List<OrderStatus> statusList = new ArrayList<>();
    private LocalDateTime dateCreated;

}
