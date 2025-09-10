package com.tap.Daoimpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.tap.Dao.OrderDAO;
public class OrderDAOImpl implements OrderDAO {
    private Connection conn;

    public OrderDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public int createOrder(int userId, int restaurantId, double totalAmount, String paymentType) throws Exception {
        String sql = "INSERT INTO orders (user_id, restaurant_id, total_amount, payment_type, status, created_at) VALUES (?, ?, ?, ?, 'Placed', NOW())";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, userId);
            ps.setInt(2, restaurantId);
            ps.setDouble(3, totalAmount);
            ps.setString(4, paymentType);

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // return order_id
            } else {
                throw new SQLException("Failed to get order ID.");
            }
        }
    }

    @Override
    public void addOrderItem(int orderId, int menuId, int quantity, double totalPrice) throws Exception {
        String sql = "INSERT INTO order_items (order_id, menu_id, quantity, total_price) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setInt(2, menuId);
            ps.setInt(3, quantity);
            ps.setDouble(4, totalPrice);
            ps.executeUpdate();
        }
    }
}

