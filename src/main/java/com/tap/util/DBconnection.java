package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

	public static String url="jdbc:mysql://localhost:3306/food_app";
	public static String username="root";
	public static String password="root";
	public static Connection connection;
	
	public static Connection getConnection(){
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
				connection=DriverManager.getConnection(url,username,password);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		    catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		   }
		return connection;
		
		
		
		
	}
}
