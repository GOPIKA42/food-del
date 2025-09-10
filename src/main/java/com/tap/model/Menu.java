package com.tap.model;

import java.math.BigDecimal;

public class Menu {

	private int id;
    private int restaurantId;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private boolean isAvailable;
    private String image;
    
    public Menu() {
		// TODO Auto-generated constructor stub
	}

	public Menu(int id, int restaurantId, String name, String description, BigDecimal price, String category,
			boolean isAvailable, String image) {
		super();
		this.id = id;
		this.restaurantId = restaurantId;
		this.name = name;
		this.description = description;
		this.price = price;
		this.category = category;
		this.isAvailable = isAvailable;
		this.image=image;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
    
    public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	@Override
    public String toString() {
    	   return "Menu{" +
    	            "id=" + id +
    	            ", restaurantId=" + restaurantId +
    	            ", name='" + name + '\'' +
    	            ", description='" + description + '\'' +
    	            ", price=" + price +
    	            ", category='" + category + '\'' +
    	            ", available=" + isAvailable +
    	            '}';
    }
}
