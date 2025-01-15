package com.restaurant.dao.operations;

import com.restaurant.dao.DataSource;
import com.restaurant.dao.mapper.DishIngredientMapper;
import com.restaurant.dao.mapper.IngredientMapper;
import com.restaurant.dao.mapper.OrderMapper;
import com.restaurant.model.*;
import com.restaurant.service.exception.ServerException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class OrderCrudOperations {
    private final DataSource dataSource;
    private final IngredientMapper ingredientMapper;
    private final DishIngredientMapper dishIngredientMapper;
    private final PriceCrudOperations priceCrudOperations;
    private final StockMovementCrudOperations stockMovementCrudOperations;


    public Order findByReference(String reference) {
        String orderQuery = "SELECT id_order, reference, date FROM public.\"orders\" WHERE reference = ?";
        String dishOrderQuery = """
        SELECT id_dishorder, quantity, id_dish, name, price
        FROM dish_order
        JOIN dish ON id_dish = id_dish
        WHERE id_order = ?
    """;
        String dishOrderStatusQuery = """
        SELECT id_dishorderstatut, orderstatut, date
        FROM "dishorderstatut"
        WHERE id_dishOrder = ?
        ORDER BY date ASC
    """;
        String orderStatusQuery = """
        SELECT id_orderstatuts, status, date
        FROM order_statut
        WHERE id_order = ?
        ORDER BY date ASC
    """;

        try (Connection connection = dataSource.getConnection();
             PreparedStatement orderStmt = connection.prepareStatement(orderQuery)) {

            orderStmt.setString(1, reference);
            try (ResultSet orderRs = orderStmt.executeQuery()) {
                if (orderRs.next()) {
                    Long orderId = orderRs.getLong("id_order");

                    Order order = Order.builder()
                            .id(orderId)
                            .reference(orderRs.getString("reference"))
                            .dateCreated(orderRs.getTimestamp("date").toLocalDateTime())
                            .build();

                    List<DishOrder> dishOrders = new ArrayList<>();
                    try (PreparedStatement dishStmt = connection.prepareStatement(dishOrderQuery)) {
                        dishStmt.setLong(1, orderId);
                        try (ResultSet dishRs = dishStmt.executeQuery()) {
                            while (dishRs.next()) {
                                Long dishOrderId = dishRs.getLong("id_dishorder");

                                // 1.1. Mapper le plat
                                Dish dish = Dish.builder()
                                        .id(dishRs.getLong("id_dish"))
                                        .name(dishRs.getString("name"))
                                        .price(dishRs.getDouble("price"))
                                        .build();

                                List<DishOrderStatus> dishOrderStatuses = new ArrayList<>();
                                try (PreparedStatement dishStatusStmt = connection.prepareStatement(dishOrderStatusQuery)) {
                                    dishStatusStmt.setLong(1, dishOrderId);
                                    try (ResultSet statusRs = dishStatusStmt.executeQuery()) {
                                        while (statusRs.next()) {
                                            DishOrderStatus status = DishOrderStatus.builder()
                                                    .id(statusRs.getLong("id_Dishorderstatut"))
                                                    .status(Status.valueOf(statusRs.getString("orderstatut")))
                                                    .dateCreated(statusRs.getTimestamp("date").toLocalDateTime())
                                                    .build();
                                            dishOrderStatuses.add(status);
                                        }
                                    }
                                }

                                DishOrder dishOrder = DishOrder.builder()
                                        .id(dishOrderId)
                                        .dish(dish)
                                        .quantity(dishRs.getDouble("quantity"))
                                        .statusList(dishOrderStatuses)
                                        .build();

                                dishOrders.add(dishOrder);
                            }
                        }
                    }
                    order.setDishOrders(dishOrders);

                    List<OrderStatus> orderStatuses = new ArrayList<>();
                    try (PreparedStatement statusStmt = connection.prepareStatement(orderStatusQuery)) {
                        statusStmt.setLong(1, orderId);
                        try (ResultSet statusRs = statusStmt.executeQuery()) {
                            while (statusRs.next()) {
                                OrderStatus status = OrderStatus.builder()
                                        .id(statusRs.getLong("id_orderstatuts"))
                                        .status(Status.valueOf(statusRs.getString("status")))
                                        .date(statusRs.getTimestamp("date").toLocalDateTime())
                                        .build();
                                orderStatuses.add(status);
                            }
                        }
                    }
                    order.setStatusList(orderStatuses);

                    return order;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Order deleteDishOrdersByOrderId(Long orderId) {
        String query = "DELETE FROM order_statut WHERE id_order = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setLong(1, orderId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public void insertDishOrder(Long orderId, Long dishId, double quantity) {
        String query = "INSERT INTO dish_order (id_order, id_dish, quantity) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setLong(1, orderId);
            stmt.setLong(2, dishId);
            stmt.setDouble(3, quantity);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertOrderStatus(Long orderId, Status status) {
        String query = "INSERT INTO order_statut (status, date, id_order) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status.name());
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, orderId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertDishOrderStatus(Long dishOrderId, Status status) {
        String query = "INSERT INTO dishorderstatut (orderstatut, date, id_dishorder) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status.name());
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, dishOrderId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Long> getDishOrderIds(Long orderId) {
        String query = "SELECT id_dishOrder FROM dish_order WHERE id_order = ?";
        List<Long> ids = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setLong(1, orderId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getLong("id_dishOrder"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return ids;
    }

    public void updateDishOrderStatus(Long dishOrderId, DishOrderStatus status) {
        String sql = "INSERT INTO dishorderstatut (id_dishorder, orderstatut, date) VALUES (?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, dishOrderId);
            stmt.setString(2, status.getStatus().name());
            stmt.setTimestamp(3, Timestamp.valueOf(status.getDateCreated()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour du statut du plat", e);
        }
    }

    public void updateOrderStatus(Long orderId, Status status) {
        String sql = "UPDATE order_statut SET status = ? WHERE id_order = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status.name());
            stmt.setLong(2, orderId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour du statut de la commande", e);
        }
    }


}
