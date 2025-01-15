package com.restaurant.dao.mapper;

import com.restaurant.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Component
@RequiredArgsConstructor
    public class OrderMapper {
        public static Order mapToOrder(ResultSet rs) throws SQLException {
            Long id = rs.getLong("id_order");
            String reference = rs.getString("reference");
            LocalDateTime dateCreated = rs.getTimestamp("date").toLocalDateTime();

            return new Order(id, reference, new ArrayList<>(), new ArrayList<>(), dateCreated);
        }
    }

