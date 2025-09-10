package com.tap.Dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface RestaurantDAO {
	
    List<Restaurant> getAllRes();
	
	void addRes(Restaurant res);
	
	void updateRes(Restaurant res);
	
	boolean deleteRes(int id);
	
	Restaurant getRes(int id);

}
