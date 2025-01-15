package com.restaurant.endpoint;

import com.restaurant.endpoint.rest.DishRest;
import com.restaurant.model.Dish;
import com.restaurant.model.DishIngredient;
import com.restaurant.model.Ingredient;
import com.restaurant.model.ProcessingType;
import com.restaurant.service.DishService;
import com.restaurant.service.IngredientService;
import com.restaurant.service.OrderService;
import com.restaurant.service.PointOfSaleClientService;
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
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import static org.springframework.http.HttpStatus.NOT_FOUND;


@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final PointOfSaleClientService pointOfSaleClientService;

    public DashboardController(PointOfSaleClientService pointOfSaleClientService) {
        this.pointOfSaleClientService = pointOfSaleClientService;
    }

    @GetMapping("/ingredients/count")
    public Map<String, Object> getOrderCountFromPointOfSale() {
        // L'URL du point de vente (à adapter)
        String pointOfSaleUrl = "http://localhost:8080";

        List<Ingredient> orders = pointOfSaleClientService.fetchOrdersFromPointOfSale(pointOfSaleUrl);
        int numberOfOrders = orders != null ? orders.size() : 0;

        return Map.of(
                "pointOfSaleUrl", pointOfSaleUrl,
                "numberOfOrders", numberOfOrders
        );
    }
}
