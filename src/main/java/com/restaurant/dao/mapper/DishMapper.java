package com.restaurant.dao.mapper;

import com.restaurant.model.Dish;
import com.restaurant.model.DishIngredient;
import com.restaurant.dao.operations.IngredientCrudOperations;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.util.List;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class DishMapper implements Function<ResultSet, Dish> {
    private final IngredientCrudOperations ingredientCrudOperations;

    @SneakyThrows
    @Override
    public Dish apply(ResultSet resultSet) {
        Long idDish = resultSet.getLong("id");

        Dish dish = new Dish();
        dish.setId(idDish);
        dish.setName(resultSet.getString("name"));
        dish.setPrice(resultSet.getDouble("price"));

        List<DishIngredient> dishIngredients = ingredientCrudOperations.findByDishId(idDish);
        dish.setDishIngredients(dishIngredients);
//        dish.getGrossMargin();
//        dish.getAvailableQuantity();

        return dish;
    }
}
