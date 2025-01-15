package com.restaurant.service;

import com.restaurant.model.Ingredient;
import com.restaurant.model.Order;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class PointOfSaleClientService {

    private final RestTemplate restTemplate;

    public PointOfSaleClientService(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }

    public List<Ingredient> fetchOrdersFromPointOfSale(String pointOfSaleUrl) {
        ResponseEntity<List<Ingredient>> response = restTemplate.exchange(
                pointOfSaleUrl + "/ingredients",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Ingredient>>() {}
        );
        return response.getBody();
    }
}

