package com.tap.Dao;

import java.util.List;

import com.tap.model.Menu;

public interface MenuDAO {
	
	 List<Menu> getAllMenu();
		
		void addMenu(Menu menu);
		
		void updateMenu(Menu menu);
		
		boolean deleteMenu(int id);
		
		Menu getMenu(int id);
		
		List<Menu> getMenuByRestaurantId(int restaurantId);
}
