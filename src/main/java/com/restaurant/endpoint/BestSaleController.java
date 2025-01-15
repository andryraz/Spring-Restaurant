package com.restaurant.endpoint;

import com.restaurant.endpoint.rest.BestSale;
import com.restaurant.service.BestSaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/bestSales")
@RequiredArgsConstructor
public class BestSaleController {

    private final BestSaleService bestSaleService;

    @GetMapping
    public ResponseEntity<List<BestSale>> getBestSales(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        List<BestSale> bestSales = bestSaleService.getBestSales(startDate, endDate);
        return ResponseEntity.ok(bestSales);
    }
}
