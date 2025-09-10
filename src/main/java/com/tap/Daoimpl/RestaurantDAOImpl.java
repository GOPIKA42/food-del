package com.tap.Daoimpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.model.User;
import com.tap.util.DBconnection;

public class RestaurantDAOImpl implements RestaurantDAO {
	
	
	String INSERT="INSERT into `restaurant` (`id`,`name`,`address`,`phone`,`isOpen`,`deliveryFee`,`openingTime`,`closingTime`,`estimatedDeliveryTime`,`rating`,`image`) values(?,?,?,?,?,?,?,?,?,?,?)";
	public String UPDATE="UPDATE `restaurant` SET `name`= ? , `userName`= ?  , `password`= ?,`email`= ?,`phoneNumber`= ? ,`address`= ?  WHERE `user_id` = ?";
	public String SELECT="SELECT * from restaurant WHERE id=?";
	public String DELETE="DELETE from restaurant WHERE user_id=?";
	public String SELECTALL="SELECT * from restaurant";

	@Override
	public List<Restaurant> getAllRes() {
		 List<Restaurant> userList = new ArrayList<>();
			try(Connection connection=DBconnection.getConnection();
					   PreparedStatement preparedStatement=connection.prepareStatement(SELECTALL);
					   ResultSet resultSet = preparedStatement.executeQuery())
					{
						
						
						
				while (resultSet.next()) {
					    int id1 = resultSet.getInt("id");
			            String name = resultSet.getString("name");
			            String address = resultSet.getString("address");
			            String phone = resultSet.getString("phone");
			            boolean isOpen = resultSet.getBoolean("isOpen");
			            BigDecimal deliveryFee = resultSet.getBigDecimal("deliveryFee");

			            // Convert SQL TIME to LocalTime
			            LocalTime openingTime = resultSet.getTime("openingTime").toLocalTime();
			            LocalTime closingTime = resultSet.getTime("closingTime").toLocalTime();

			            // Duration is stored as INT (minutes), so read as int and convert
			            int estimatedMinutes = resultSet.getInt("estimatedDeliveryTime");
			            Duration estimatedDeliveryTime = Duration.ofMinutes(estimatedMinutes);

			            double rating = resultSet.getDouble("rating");
			            String image=resultSet.getString("image");

			            Restaurant res = new Restaurant(id1, name, address, phone, isOpen, deliveryFee,
                            openingTime, closingTime, estimatedDeliveryTime, rating,image);
		            userList.add(res);
						
						
					}
				
					}
					
					 catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			return userList;
	}

	@Override
	public void addRes(Restaurant res) {

		try(Connection connection=DBconnection.getConnection();
				   PreparedStatement preparedStatement=connection.prepareStatement(INSERT))
				{
					
			    preparedStatement.setInt(1, res.getId());
		        preparedStatement.setString(2, res.getName());
		        preparedStatement.setString(3, res.getAddress());
		        preparedStatement.setString(4, res.getPhone());
		        preparedStatement.setBoolean(5, res.isOpen());
		        preparedStatement.setBigDecimal(6, res.getDeliveryFee());
		        preparedStatement.setTime(7, Time.valueOf(res.getOpeningTime())); // LocalTime -> SQL Time
		        preparedStatement.setTime(8, Time.valueOf(res.getClosingTime())); // LocalTime -> SQL Time
		        preparedStatement.setInt(9, (int) res.getEstimatedDeliveryTime().toMinutes()); // Duration -> minutes
		        preparedStatement.setDouble(10, res.getRating());
		        preparedStatement.setString(11, res.getImage());


		        int rowsAffected = preparedStatement.executeUpdate();
		        System.out.println(rowsAffected + " row(s) inserted.");
					
					
				}
				
				 catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	}

	@Override
	public void updateRes(Restaurant res) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean deleteRes(int id) {
		boolean rowsAffected=false;
		try(Connection connection=DBconnection.getConnection();
				   PreparedStatement preparedStatement=connection.prepareStatement(DELETE))
				{
					
			    preparedStatement.setInt(1, id);
		        

		        rowsAffected = preparedStatement.executeUpdate() >0;
		        System.out.println(rowsAffected + " row(s) inserted.");
					
					
				}
				
				 catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		return rowsAffected;
	}

	@Override
	public Restaurant getRes(int id) {
		 Restaurant res = null;
		    
		    String SELECT = "SELECT * FROM restaurant WHERE id = ?";

		    try (Connection connection = DBconnection.getConnection();
		         PreparedStatement preparedStatement = connection.prepareStatement(SELECT)) {

		        preparedStatement.setInt(1, id);

		        ResultSet resultSet = preparedStatement.executeQuery();

		        while (resultSet.next()) {
		            int id1 = resultSet.getInt("id");
		            String name = resultSet.getString("name");
		            String address = resultSet.getString("address");
		            String phone = resultSet.getString("phone");
		            boolean isOpen = resultSet.getBoolean("isOpen");
		            BigDecimal deliveryFee = resultSet.getBigDecimal("deliveryFee");

		            // Convert SQL TIME to LocalTime
		            LocalTime openingTime = resultSet.getTime("openingTime").toLocalTime();
		            LocalTime closingTime = resultSet.getTime("closingTime").toLocalTime();

		            // Duration is stored as INT (minutes), so read as int and convert
		            int estimatedMinutes = resultSet.getInt("estimatedDeliveryTime");
		            Duration estimatedDeliveryTime = Duration.ofMinutes(estimatedMinutes);

		            double rating = resultSet.getDouble("rating");

		            // Create Restaurant object using constructor
		            res = new Restaurant(id1, name, address, phone, isOpen, deliveryFee,
		                                 openingTime, closingTime, estimatedDeliveryTime, rating);
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return res;
		}
	}


