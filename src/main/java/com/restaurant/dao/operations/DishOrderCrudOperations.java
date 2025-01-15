package com.restaurant.dao.operations;


import com.restaurant.endpoint.rest.BestSale;

import java.time.LocalDate;
import java.util.List;

public interface DishOrderCrudOperations {
    List<BestSale> findBestSalesBetween(LocalDate startDate, LocalDate endDate);
}
