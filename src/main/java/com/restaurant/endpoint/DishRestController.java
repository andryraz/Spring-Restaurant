package com.restaurant.endpoint;

import com.restaurant.endpoint.mapper.IngredientRestMapper;
import com.restaurant.endpoint.rest.DishRest;
import com.restaurant.model.Dish;
import com.restaurant.model.DishIngredient;
import com.restaurant.model.ProcessingType;
import com.restaurant.service.DishService;
import com.restaurant.service.IngredientService;
import com.restaurant.service.OrderService;
import com.restaurant.service.exception.ClientException;
import com.restaurant.service.exception.NotFoundException;
import com.restaurant.service.exception.ServerException;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequiredArgsConstructor
public class DishRestController {
    private final DishService dishService;
    private final OrderService orderService;


    @GetMapping("/dishes")
    public ResponseEntity<List<Dish>> getDishes(
            @RequestParam(name = "page", defaultValue = "1", required = false) Integer page,
            @RequestParam(name = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        List<Dish> dishes = dishService.getAll(page, pageSize);
        return ResponseEntity.ok(dishes);
    }


    @GetMapping("/dishes/{id}")
    public Dish getDishById(@PathVariable Long id) {
        return dishService.getDishById(id);
    }

    @PostMapping("/dishes")
    public ResponseEntity<Object> saveDish(@RequestBody List<Dish>  dish) {
        try {
            return ResponseEntity.ok().body(dishService.saveDish(dish));
        } catch (ClientException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (NotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(e.getMessage());
        } catch (ServerException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PutMapping("/dishes/{id}/ingredients,")
    public ResponseEntity<Dish> addIngredientsToDish(
            @PathVariable Long id,
            @RequestBody List<DishIngredient> dishIngredients) {
//        Dish updatedDish = dishService.addIngredientsToDish(id, dishIngredients);
//        return ResponseEntity.ok(updatedDish);
        throw new UnsupportedOperationException("Not supported yet.");
    }


    @GetMapping("/dishes/{id}/processingTime")

    public ResponseEntity<Double> getProcessingTime(
            @PathVariable("id") Long dishId,
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end,
            @RequestParam(value = "unit", defaultValue = "SECOND", required = false) TimeUnit unit,
            @RequestParam(value = "type", defaultValue = "MOYEN", required = false) ProcessingType type
    ) {
        double duration = orderService.getProcessingTime(dishId, start, end, unit, type);
        return ResponseEntity.ok(duration);
    }
}
