package com.restaurant.service;

import com.restaurant.dao.operations.DishCrudOperations;
import com.restaurant.dao.operations.OrderCrudOperations;
import com.restaurant.dao.operations.DishOrderStatutCrudOperations;
import com.restaurant.endpoint.rest.OrderDishInput;
import com.restaurant.endpoint.rest.UpdateOrderRequest;
import com.restaurant.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;


@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderCrudOperations orderCrudOperations;
    private final DishOrderStatutCrudOperations dishOrderStatutCrudOperations;

    public Order getOrderByReference(String reference) {
        return orderCrudOperations.findByReference(reference);
    }


    public Order deleteDishOrdersByOrderId(Long orderId) {
        return orderCrudOperations.deleteDishOrdersByOrderId(orderId);
    }


    public Order updateOrderDishes(String reference, UpdateOrderRequest request) {
        Order order = orderCrudOperations.findByReference(reference);
        Long orderId = order.getId();

        orderCrudOperations.deleteDishOrdersByOrderId(orderId);

        for (OrderDishInput input : request.getDishes()) {
            orderCrudOperations.insertDishOrder(orderId, input.getDishId(), input.getQuantity());
        }

        orderCrudOperations.insertOrderStatus(orderId, request.getStatus());


        if (request.getStatus() == Status.CONFIRMÉ) {
            List<Long> dishOrderIds = orderCrudOperations.getDishOrderIds(orderId);
            for (Long id : dishOrderIds) {
                orderCrudOperations.insertDishOrderStatus(id, Status.CONFIRMÉ);
            }
        }

        return orderCrudOperations.findByReference(reference);
    }


    public DishOrder updateDishStatus(String reference, Long dishId, Status newStatus) {
        Order order = orderCrudOperations.findByReference(reference);

        DishOrder dishOrder = order.getDishOrders().stream()
                .filter(doe -> doe.getDish().getId().equals(dishId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Dish not found in the order"));
        DishOrderStatus status = DishOrderStatus.builder()
                .status(newStatus)
                .dateCreated(LocalDateTime.now())
                .build();

        dishOrder.getStatusList().add(status);

        orderCrudOperations.updateDishOrderStatus(dishOrder.getId(), status);

        updateOrderStatusIfNeeded(order);

        return dishOrder;
    }

        public double getProcessingTime(
                Long dishId,
                LocalDateTime start,
                LocalDateTime end,
                TimeUnit unit,
                ProcessingType type
        ) {
            List<Long> durationsInSeconds = dishOrderStatutCrudOperations.getProcessingDurations(dishId, start, end);

            if (durationsInSeconds.isEmpty()) {
                return 0.0;
            }

            long result;
            switch (type) {
                case MINIMUM -> result = Collections.min(durationsInSeconds);
                case MAXIMUM -> result = Collections.max(durationsInSeconds);
                default -> result = (long) durationsInSeconds.stream().mapToLong(Long::longValue).average().orElse(0);
            }

            return switch (unit) {
                case HOURS -> result / 3600.0;
                case MINUTES-> result / 60.0;
                default -> result;
            };
        }

    private void updateOrderStatusIfNeeded(Order order) {
        boolean allPrepared = order.getDishOrders().stream()
                .allMatch(dishOrder -> dishOrder.getStatusList().stream()
                        .anyMatch(status -> status.getStatus() == Status.EN_PRÉPARATION));

        if (allPrepared && order.getDishOrders().stream()
                .allMatch(dishOrder -> dishOrder.getStatusList().stream()
                        .anyMatch(status -> status.getStatus() == Status.TERMINÉ))) {
            orderCrudOperations.updateOrderStatus(order.getId(), Status.TERMINÉ);
        }

        if (order.getDishOrders().stream()
                .allMatch(dishOrder -> dishOrder.getStatusList().stream()
                        .anyMatch(status -> status.getStatus() == Status.SERVI))) {
            orderCrudOperations.updateOrderStatus(order.getId(), Status.SERVI);
        }
    }
}
