package com.restaurant.dao.operations;

import com.restaurant.dao.DataSource;
import com.restaurant.endpoint.rest.BestSale;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class DishOrderCrudOperationsImpl implements  DishOrderCrudOperations {

    private final DataSource dataSource;

    @Override
    public List<BestSale> findBestSalesBetween(LocalDate startDate, LocalDate endDate) {
        List<BestSale> result = new ArrayList<>();
        String sql = """
                SELECT
                             d.name AS dish_name,
                              SUM(dr.quantity) AS total_quantity,
                              SUM(dr.quantity * di.required_quantity * p.amount) AS total_amount
                              FROM dish_order dr
                              JOIN dish d ON d.id = dr.id_dish
                              JOIN orders o ON o.id_order = dr.id_order
                              JOIN order_statut os ON os.id_order = o.id_order
                              JOIN dish_ingredient di ON di.id_dish = d.id
                              JOIN price p ON p.id_ingredient = di.id_ingredient
                              AND DATE(p.date_value) = DATE(o.date)
                              WHERE os.status = 'SERVI'
                              AND o.date BETWEEN ? AND ?
                              GROUP BY d.name
                              ORDER BY total_quantity DESC
                """;
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(startDate));
            stmt.setDate(2, Date.valueOf(endDate));
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                result.add(new BestSale(
                        rs.getString("dish_name"),
                        rs.getInt("total_quantity"),
                        rs.getBigDecimal("total_amount")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}
