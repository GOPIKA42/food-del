package com.tap.Dao;

import java.util.List;

import com.tap.model.User;

public interface UserDAO {
	
	List<User> getAllUser();
	
	void addUser(User user);
	
	void updateUser(User user);
	
	boolean deleteUser(int id);
	
	User getUser(int id);
}
