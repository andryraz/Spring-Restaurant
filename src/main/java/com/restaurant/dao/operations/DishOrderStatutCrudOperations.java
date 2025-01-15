package com.restaurant.dao.operations;

import com.restaurant.dao.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class DishOrderStatutCrudOperations {
    private final DataSource dataSource;

    public List<Long> getProcessingDurations(Long dishId, LocalDateTime start, LocalDateTime end) {
        String query = """
            SELECT dos1.date AS start_time, dos2.date AS end_time
            FROM dishOrderstatut dos1
            JOIN dishorderstatut dos2 ON dos1.id_dishOrder = dos2.id_dishOrder
            JOIN dish_order da ON da.id_dishorder = dos1.id_dishorder
            JOIN orders o ON o.id_order = da.id_order
            JOIN order_statut os ON os.id_order = o.id_order
            WHERE da.id_dish = ?
              AND dos1.orderstatut = 'EN_PRÉPARATION'
              AND dos2.orderstatut = 'SERVI'
              AND dos1.date BETWEEN ? AND ?
              AND dos2.date BETWEEN ? AND ?
              AND os.status = 'SERVI'
        """;

        List<Long> durations = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setLong(1, dishId);
            stmt.setTimestamp(2, Timestamp.valueOf(start));
            stmt.setTimestamp(3, Timestamp.valueOf(end));
            stmt.setTimestamp(4, Timestamp.valueOf(start));
            stmt.setTimestamp(5, Timestamp.valueOf(end));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Timestamp startTime = rs.getTimestamp("start_time");
                    Timestamp endTime = rs.getTimestamp("end_time");

                    if (startTime != null && endTime != null) {
                        long durationInSeconds = Duration.between(startTime.toLocalDateTime(), endTime.toLocalDateTime()).getSeconds();
                        durations.add(durationInSeconds);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return durations;
    }
}
