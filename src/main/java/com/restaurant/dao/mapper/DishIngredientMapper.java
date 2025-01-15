package com.restaurant.dao.mapper;

import com.restaurant.model.DishIngredient;
import com.restaurant.model.Ingredient;
import com.restaurant.model.Unit;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class DishIngredientMapper {

    public DishIngredient apply(ResultSet resultSet, Ingredient ingredient) throws SQLException {
        DishIngredient dishIngredient = new DishIngredient();
        dishIngredient.setId(resultSet.getLong("dish_ingredient_id"));
        dishIngredient.setRequiredQuantity(resultSet.getDouble("required_quantity"));
        dishIngredient.setUnit(Unit.valueOf(resultSet.getString("unit")));
        dishIngredient.setIngredient(ingredient);
        return dishIngredient;
    }
}
