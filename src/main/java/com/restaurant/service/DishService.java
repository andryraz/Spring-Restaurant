package com.restaurant.service;

import com.restaurant.dao.operations.DishCrudOperations;
import com.restaurant.dao.operations.IngredientCrudOperations;
import com.restaurant.model.Dish;
import com.restaurant.model.Ingredient;
import com.restaurant.model.Price;
import com.restaurant.service.exception.ClientException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor

public class DishService {
    private final DishCrudOperations dishCrudOperations;

    public List<Dish> getAll(int page, int size) {
        return dishCrudOperations.getAll(page, size);
    }

    public Dish getDishById(Long id) {
        return dishCrudOperations.findById(id);
    }

    public List<Dish> saveDish(List<Dish> dish) {
       return  dishCrudOperations.saveAll(dish);
    }

}
