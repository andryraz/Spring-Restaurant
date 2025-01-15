package com.restaurant.service;

import com.restaurant.dao.operations.DishOrderCrudOperations;
import com.restaurant.endpoint.rest.BestSale;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BestSaleServiceImpl implements BestSaleService {

    private final DishOrderCrudOperations dishOrderRepository;

    @Override
    public List<BestSale> getBestSales(LocalDate startDate, LocalDate endDate) {
        if (startDate == null) {
            startDate = LocalDate.now().minusDays(30);
        }
        if (endDate == null) {
            endDate = LocalDate.now();
        }

        return dishOrderRepository.findBestSalesBetween(startDate, endDate);
    }
}
