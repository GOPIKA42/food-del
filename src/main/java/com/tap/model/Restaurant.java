package com.tap.model;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalTime;

public class Restaurant {
	
	private int id;
	private String name;
	private String address;
	private String phone;
	private boolean isOpen;
	private BigDecimal deliveryFee;
	private LocalTime openingTime;
	private LocalTime closingTime;
	private Duration estimatedDeliveryTime;
	private double rating;
	private String image;

	
	public Restaurant() {
		// TODO Auto-generated constructor stub
	}


	public Restaurant(int id, String name, String address, String phone, boolean isOpen, BigDecimal deliveryFee,
			LocalTime openingTime, LocalTime closingTime, Duration estimatedDeliveryTime, double rating) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.phone = phone;
		this.isOpen = isOpen;
		this.deliveryFee = deliveryFee;
		this.openingTime = openingTime;
		this.closingTime = closingTime;
		this.estimatedDeliveryTime = estimatedDeliveryTime;
		this.rating = rating;
	}
	


	public Restaurant(int id, String name, String address, String phone, boolean isOpen, BigDecimal deliveryFee,
			LocalTime openingTime, LocalTime closingTime, Duration estimatedDeliveryTime, double rating, String image) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.phone = phone;
		this.isOpen = isOpen;
		this.deliveryFee = deliveryFee;
		this.openingTime = openingTime;
		this.closingTime = closingTime;
		this.estimatedDeliveryTime = estimatedDeliveryTime;
		this.rating = rating;
		this.image = image;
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


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public boolean isOpen() {
		return isOpen;
	}


	public void setOpen(boolean isOpen) {
		this.isOpen = isOpen;
	}


	public BigDecimal getDeliveryFee() {
		return deliveryFee;
	}


	public void setDeliveryFee(BigDecimal deliveryFee) {
		this.deliveryFee = deliveryFee;
	}


	public LocalTime getOpeningTime() {
		return openingTime;
	}


	public void setOpeningTime(LocalTime openingTime) {
		this.openingTime = openingTime;
	}


	public LocalTime getClosingTime() {
		return closingTime;
	}


	public void setClosingTime(LocalTime closingTime) {
		this.closingTime = closingTime;
	}


	public Duration getEstimatedDeliveryTime() {
		return estimatedDeliveryTime;
	}


	public void setEstimatedDeliveryTime(Duration estimatedDeliveryTime) {
		this.estimatedDeliveryTime = estimatedDeliveryTime;
	}


	public double getRating() {
		return rating;
	}


	public void setRating(double rating) {
		this.rating = rating;
	}
	
	public String getImage() {
	    return image;
	}

	public void setImage(String image) {
	    this.image = image;
	}
	
	@Override
	public String toString() {
		 return "Restaurant {" +
		            "id=" + id +
		            ", name='" + name + '\'' +
		            ", address='" + address + '\'' +
		            ", phone='" + phone + '\'' +
		            ", isOpen=" + isOpen +
		            ", deliveryFee=" + deliveryFee +
		            ", openingTime=" + openingTime +
		            ", closingTime=" + closingTime +
		            ", estimatedDeliveryTime=" + estimatedDeliveryTime +
		            ", rating=" + rating +
		            '}';
	}


}

