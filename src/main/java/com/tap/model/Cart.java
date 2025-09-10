package com.tap.model;

import java.math.BigDecimal;
import java.util.*;
public class Cart {

	private Map<Integer, CartItem> items = new HashMap<>();

    // Add a new item to cart
    public void addItemToCart(CartItem item) {
        if (items.containsKey(item.getId())) {
            CartItem existing = items.get(item.getId());
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
        } else {
            items.put(item.getId(), item);
        }
    }

    // Update quantity of a specific item by id
    public void updateCartItem(int id, int newQuantity) {
        if (items.containsKey(id)) {
            if (newQuantity <= 0) {
                items.remove(id);
                System.out.println("Item removed because quantity was set to 0.");
            } else {
                items.get(id).setQuantity(newQuantity);
            }
        } else {
            System.out.println("Item not found in cart.");
        }
    }

    // Delete an item from cart
    public void deleteCartItem(int id) {
        if (items.containsKey(id)) {
            items.remove(id);
        } else {
            System.out.println("Item not found in cart.");
        }
    }

    // Optional: View all items
    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            for (CartItem item : items.values()) {
                System.out.println(item);
            }
        }
    }
    
    public Map<Integer, CartItem> getItems() {
        return items;
    }

    public BigDecimal getTotalPrice() {
        return items.values().stream()
            .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }



    public void clear() {
        items.clear();
    }

}
