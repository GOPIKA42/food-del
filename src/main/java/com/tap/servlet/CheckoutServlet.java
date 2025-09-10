package com.tap.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.util.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	   System.out.println("CheckoutServlet triggered");
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        Integer userId = (Integer) session.getAttribute("userId");
        Integer restaurantId = (Integer) session.getAttribute("restaurantId");
        String deliveryAddress = (String) session.getAttribute("userAddress"); // fallback

        if (deliveryAddress == null || deliveryAddress.trim().isEmpty()) {
            // Or get from form if available
            deliveryAddress = request.getParameter("userAddress");
        }

        if (cart == null || userId == null || restaurantId == null) {
            response.sendRedirect("cart.jsp"); // fallback
            return;
        }

        BigDecimal totalAmount = cart.getTotalPrice();

        try (Connection conn = DBconnection.getConnection()) {

            // Step 1: Insert into `orders`
            String insertOrderSQL = "INSERT INTO orders (user_id, restaurant_id, total_amount, delivery_address, status, order_date) VALUES (?, ?, ?, ?, ?, NOW())";
            PreparedStatement psOrder = conn.prepareStatement(insertOrderSQL, Statement.RETURN_GENERATED_KEYS);

            psOrder.setInt(1, userId);
            psOrder.setInt(2, restaurantId);
            psOrder.setBigDecimal(3, totalAmount);
            psOrder.setString(4, deliveryAddress);
            psOrder.setString(5, "pending");

            psOrder.executeUpdate();

            ResultSet generatedKeys = psOrder.getGeneratedKeys();
            int orderId = -1;
            if (generatedKeys.next()) {
                orderId = generatedKeys.getInt(1);
            }
            
            if (orderId == -1) {
                throw new SQLException("Order ID not generated.");
            }


            // Step 2: Insert each item into `order_items`
            String insertItemSQL = "INSERT INTO order_items (order_id, menu_id, quantity, total_price) VALUES (?, ?, ?, ?)";
            PreparedStatement psItem = conn.prepareStatement(insertItemSQL);

            for (CartItem item : cart.getItems().values()) {
                psItem.setInt(1, orderId);
                psItem.setInt(2, item.getId());
                psItem.setInt(3, item.getQuantity());
                psItem.setBigDecimal(4, item.getTotalPrice());
                psItem.addBatch();
            }

            psItem.executeBatch();

            // Step 3: Clear cart after order placed
            session.removeAttribute("cart");
            session.removeAttribute("restaurantId");

            response.sendRedirect("orderSuccess.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Error while placing order.");
        }
    }
}
