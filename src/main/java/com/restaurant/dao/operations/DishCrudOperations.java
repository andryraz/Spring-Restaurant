package com.restaurant.dao.operations;

import com.restaurant.dao.DataSource;
import com.restaurant.dao.mapper.IngredientMapper;
import com.restaurant.dao.mapper.DishMapper;
import com.restaurant.model.Dish;
import com.restaurant.model.DishIngredient;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
@RequiredArgsConstructor
    public class DishCrudOperations implements CrudOperations<Dish> {
        private final DataSource dataSource;
        private final IngredientMapper ingredientMapper;
        private final DishMapper dishMapper;
        private final PriceCrudOperations priceCrudOperations;
        private final StockMovementCrudOperations stockMovementCrudOperations;


        @Override
        public List<Dish> getAll(int page, int size) {
            List<Dish> dishes = new ArrayList<>();
            try (Connection connection = dataSource.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "SELECT id, name, price FROM dish ORDER BY id ASC LIMIT ? OFFSET ?")) {

                statement.setInt(1, size);
                statement.setInt(2, (page - 1) * size);

                try (ResultSet resultSet = statement.executeQuery()) {
                    while (resultSet.next()) {
                        dishes.add(dishMapper.apply(resultSet));
                    }
                }
                return dishes;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }


    @Override
        public Dish findById(Long id) {
            try (Connection connection = dataSource.getConnection();
                 PreparedStatement statement = connection.prepareStatement("select d.id, d.name, d.price from dish d where id = ?")) {
                statement.setLong(1, id);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return dishMapper.apply(resultSet);
                    }
                }
                throw new RuntimeException("Dish.id=" + id + " not found");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }


        @SneakyThrows
        @Override
        public List<Dish> saveAll(List<Dish> entities) {
            List<Dish> dishes = new ArrayList<>();
            try (Connection connection = dataSource.getConnection()) {
                try (PreparedStatement statement =
                             connection.prepareStatement("insert into dish (id, name, price) values (?, ?, ?)"
                                     + " on conflict (id) do update set name=excluded.name, price=excluded.price"
                                     + " returning id, name, price")) {
                    entities.forEach(entityToSave -> {
                        try {
                            statement.setLong(1, entityToSave.getId());
                            statement.setString(2, entityToSave.getName());
                            statement.setDouble(3, entityToSave.getPrice());
                            statement.addBatch(); // group by batch so executed as one query in database
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        }
                    });
                    try (ResultSet resultSet = statement.executeQuery()) {
                        while (resultSet.next()) {
                            dishes.add(dishMapper.apply(resultSet));
                        }
                    }
                    return dishes;
                }
            }
        }
    }

