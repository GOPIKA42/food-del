package com.tap.model;

import java.math.BigDecimal;

public class CartItem {
	
    private int id;
    private String name;
    private int quantity;
    private BigDecimal price;
	private int restaurantId;
    
    public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public CartItem() {
		// TODO Auto-generated constructor stub
	}

	public CartItem(int id, String name, int quantity, BigDecimal price) {
		super();
		this.id = id;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}
	public CartItem(int menuId, int restaurantId, String itemName, int quantity, BigDecimal price) {
	    this.id = menuId;
	    this.restaurantId = restaurantId;
	    this.name = itemName;
	    this.quantity = quantity;
	    this.price = price;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
    
	public BigDecimal getTotalPrice() {
	    return price.multiply(BigDecimal.valueOf(quantity));
	}

    @Override
    public String toString() {
    	// TODO Auto-generated method stub
    	return  "CartItem{" +
        "id=" + id +
        ", name='" + name + '\'' +
        ", quantity=" + quantity +
        ", price=" + price +
        '}';
    }
}
