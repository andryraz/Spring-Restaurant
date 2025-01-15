package com.restaurant.service;

import com.restaurant.dao.operations.IngredientCrudOperations;
import com.restaurant.dao.operations.PriceCrudOperations;
import com.restaurant.dao.operations.StockMovementCrudOperations;
import com.restaurant.model.Ingredient;
import com.restaurant.model.Price;
import com.restaurant.model.StockMovement;
import com.restaurant.service.exception.ClientException;
import com.restaurant.service.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IngredientService {
    private final IngredientCrudOperations ingredientCrudOperations;
    private final PriceCrudOperations priceCrudOperations;
    private final StockMovementCrudOperations stockMovementCrudOperations;

    public List<Ingredient> getIngredientsByPrices(Double priceMinFilter, Double priceMaxFilter) {
        if (priceMinFilter != null && priceMinFilter < 0) {
            throw new ClientException("PriceMinFilter " + priceMinFilter + " is negative");
        }
        if (priceMaxFilter != null && priceMaxFilter < 0) {
            throw new ClientException("PriceMaxFilter " + priceMaxFilter + " is negative");
        }
        if (priceMinFilter != null && priceMaxFilter != null) {
            if (priceMinFilter > priceMaxFilter) {
                throw new ClientException("PriceMinFilter " + priceMinFilter + " is greater than PriceMaxFilter " + priceMaxFilter);
            }
        }

        List<Ingredient> ingredients = ingredientCrudOperations.getAll(1, 500);

        return ingredients.stream()
                .filter(ingredient -> {
                    if (priceMinFilter == null && priceMaxFilter == null) {
                        return true;
                    }
                    Double unitPrice = ingredient.getActualPrice();
                    if (priceMinFilter != null && priceMaxFilter == null) {
                        return unitPrice >= priceMinFilter;
                    }
                    if (priceMinFilter == null) {
                        return unitPrice <= priceMaxFilter;
                    }
                    return unitPrice >= priceMinFilter && unitPrice <= priceMaxFilter;
                })
                .toList();
    }

    public List<Ingredient> getAll(Integer page, Integer size) {
        return ingredientCrudOperations.getAll(page, size);
    }

    public Ingredient getById(Long id) {
        return ingredientCrudOperations.findById(id);
    }

    public List<Ingredient> saveAll(List<Ingredient> ingredients) {
        return ingredientCrudOperations.saveAll(ingredients);
    }

//    public Ingredient addPrices(Long ingredientId, List<Price> pricesToAdd) {
//        Ingredient ingredient = ingredientCrudOperations.findById(ingredientId);
//        System.out.println(ingredientId);
//        System.out.println(ingredient);
//        for (Price price : pricesToAdd) {
//            if (price.getIngredient() == null) {
//                System.out.println("⚠️ Price sans Ingredient juste avant ajout: " + price);
//            }
//        }
//        ingredient.addPrices(pricesToAdd);
//        List<Ingredient> ingredientsSaved = ingredientCrudOperations.saveAll(List.of(ingredient));
//        return ingredientsSaved.getFirst();
//    }

    public Ingredient addPrices(Long ingredientId, List<Price> prices) {
        Ingredient ingredient = ingredientCrudOperations.findById(ingredientId);
        for (Price price : prices) {
            price.setIngredient(ingredient);
        }
        priceCrudOperations.saveAll(prices);
        List<Ingredient> ingredientsSaved = ingredientCrudOperations.saveAll(List.of(ingredient));
        return  ingredientsSaved.getFirst();
    }

    public List<StockMovement> addStockMovements(Long ingredientId, List<StockMovement> stockMovements) {
        Ingredient ingredient = ingredientCrudOperations.findById(ingredientId);

        stockMovements.forEach(movement -> movement.setIngredient(ingredient));
        stockMovementCrudOperations.saveAll(stockMovements);
        return stockMovementCrudOperations.findByIdIngredient(ingredientId);

    }


}
