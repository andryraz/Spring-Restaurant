package com.restaurant.model;
import lombok.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Dish {
    private Long id;
    private String name;
    private List<DishIngredient> dishIngredients = new ArrayList<>();
    private Double price;

   public Double getGrossMargin() {
        return price - getTotalIngredientsCost();
  }

    public Double getTotalIngredientsCost() {
        return dishIngredients.stream()
                .map(dishIngredient -> dishIngredient.getIngredient().getActualPrice() * dishIngredient.getRequiredQuantity())
                .reduce(0.0, Double::sum);
    }

    public Double getAvailableQuantity() {
        return dishIngredients.stream()
                .map(dishIngredient -> dishIngredient.getIngredient().getAvailableQuantity() / dishIngredient.getRequiredQuantity())
                .min(Double::compare).orElse(0.0);
    }
}

