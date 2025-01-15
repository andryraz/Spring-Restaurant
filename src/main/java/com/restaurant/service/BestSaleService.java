package com.restaurant.service;

import com.restaurant.endpoint.rest.BestSale;

import java.time.LocalDate;
import java.util.List;

public interface BestSaleService {
    List<BestSale> getBestSales(LocalDate startDate, LocalDate endDate);
}
