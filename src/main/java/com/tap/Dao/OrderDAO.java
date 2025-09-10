package com.tap.Dao;

public interface OrderDAO {
    int createOrder(int userId, int restaurantId, double totalAmount, String paymentType) throws Exception;
    void addOrderItem(int orderId, int menuId, int quantity, double totalPrice) throws Exception;
}
