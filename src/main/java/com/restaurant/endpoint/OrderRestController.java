package com.restaurant.endpoint;
import com.restaurant.endpoint.mapper.IngredientRestMapper;
import com.restaurant.endpoint.rest.DishRest;
import com.restaurant.endpoint.rest.UpdateDishStatusRequest;
import com.restaurant.endpoint.rest.UpdateOrderRequest;
import com.restaurant.model.Dish;
import com.restaurant.model.DishIngredient;
import com.restaurant.model.DishOrder;
import com.restaurant.model.Order;
import com.restaurant.service.DishService;
import com.restaurant.service.IngredientService;
import com.restaurant.service.OrderService;
import com.restaurant.service.exception.ClientException;
import com.restaurant.service.exception.NotFoundException;
import com.restaurant.service.exception.ServerException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequiredArgsConstructor
public class OrderRestController {
    private final OrderService orderService;


    @GetMapping("/orders/{reference}")
    public ResponseEntity<Order> getOrderByReference(@PathVariable String reference) {
        Order order = orderService.getOrderByReference(reference);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(order);
    }


    @DeleteMapping ("/orders/{orderId}")
    public ResponseEntity<Order> deleteOrderById(@PathVariable Long orderId) {
        Order order = orderService.deleteDishOrdersByOrderId(orderId);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(order);
    }

    @PutMapping("/orders/{reference}/dishes")
    public ResponseEntity<Order> updateOrderDishes(
            @PathVariable String reference,
            @RequestBody UpdateOrderRequest request) {
        Order updated = orderService.updateOrderDishes(reference, request);
        return ResponseEntity.ok(updated);
    }


    @PutMapping("/orders/{reference}/dishes/{dishId}")
    public ResponseEntity<DishOrder> updateDishStatusInOrder(
            @PathVariable String reference,
            @PathVariable Long dishId,
            @RequestBody UpdateDishStatusRequest request) {
        DishOrder updatedDishOrder = orderService.updateDishStatus(reference, dishId, request.getStatus());
        return ResponseEntity.ok(updatedDishOrder);
    }

}
