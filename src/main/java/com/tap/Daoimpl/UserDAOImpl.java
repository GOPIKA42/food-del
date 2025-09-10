package com.tap.Daoimpl;

import java.sql.Timestamp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.UserDAO;
import com.tap.model.User;
import com.tap.util.DBconnection;

public class UserDAOImpl implements UserDAO{
	
	
	String INSERT="INSERT into `user` (`user_id`,`name`,`userName`,`password`,`email`,`phoneNumber`,`address`,`role`,`createDate`,`lastLoginDate`) values(?,?,?,?,?,?,?,?,?,?)";
	public String UPDATE="UPDATE `user` SET `name`= ? , `userName`= ?  , `password`= ?,`email`= ?,`phoneNumber`= ? ,`address`= ?  WHERE `user_id` = ?";
	public String SELECT="SELECT * from user WHERE user_id=?";
	public String DELETE="DELETE from user WHERE user_id=?";
	public String SELECTALL="SELECT * from user";

	


	@Override
	public List<User> getAllUser() {
		  List<User> userList = new ArrayList<>();
		try(Connection connection=DBconnection.getConnection();
				   PreparedStatement preparedStatement=connection.prepareStatement(SELECTALL);
				   ResultSet resultSet = preparedStatement.executeQuery())
				{
					
					
					
			while (resultSet.next()) {
	            int id = resultSet.getInt("user_id");
	            String name = resultSet.getString("name");
	            String userName = resultSet.getString("userName");
	            String password = resultSet.getString("password");
	            String email = resultSet.getString("email");
	            String phoneNumber = resultSet.getString("phoneNumber");
	            String address = resultSet.getString("address");
	            String role = resultSet.getString("role");
	            Timestamp createDate = resultSet.getTimestamp("createDate");
	            Timestamp lastLoginDate = resultSet.getTimestamp("lastLoginDate");

	            User user = new User(id, name, userName, password, email, phoneNumber, address, role, null,null);
	            userList.add(user);
					
					
				}
				}
				
				 catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		return userList;
	}
		
	

	@Override
	public void addUser(User user) {
		
		
		try(Connection connection=DBconnection.getConnection();
		   PreparedStatement preparedStatement=connection.prepareStatement(INSERT))
		{
			
			preparedStatement.setString(1,user.getName());
			preparedStatement.setString(2,user.getUserName());
			preparedStatement.setString(3,user.getPassword());
			preparedStatement.setString(4,user.getEmail());
			preparedStatement.setString(5,user.getPhoneNumber());
			preparedStatement.setString(6,user.getAdress());
			preparedStatement.setInt(7,user.getUserId());
			
			int res=preparedStatement.executeUpdate();
			
			System.out.print(res);
			
			
		}
		
		 catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		
	}

	@Override
	public void updateUser(User user) {
		try(Connection connection=DBconnection.getConnection();
				   PreparedStatement preparedStatement=connection.prepareStatement(UPDATE))
				{
					
					
					preparedStatement.setString(1,user.getName());
					preparedStatement.setString(2,user.getUserName());
					preparedStatement.setString(3,user.getPassword());
					preparedStatement.setString(4,user.getEmail());
					preparedStatement.setString(5,user.getPhoneNumber());
					preparedStatement.setString(6,user.getAdress());
					preparedStatement.setInt(7,user.getUserId());

					
					
					int res=preparedStatement.executeUpdate();
					
					System.out.print(res);
					
					
				}
				
				 catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

		
	}

	@Override
	public boolean deleteUser(int id) {
	
			boolean rowDeleted = false ;
			try(Connection connection=DBconnection.getConnection();
					   PreparedStatement preparedStatement=connection.prepareStatement(DELETE))
			
					{
				    
					preparedStatement.setInt(1, id);
					
				
				        rowDeleted = preparedStatement.executeUpdate() > 0;
					
					
					}
					 catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			
			   return rowDeleted;

		
	}

	@Override
	public User getUser(int id) {
		User user=null;
		try(Connection connection=DBconnection.getConnection();
				   PreparedStatement preparedStatement=connection.prepareStatement(SELECT))
		
				{
			    
				preparedStatement.setInt(1, id);
				
				ResultSet res=preparedStatement.executeQuery();	
				
				while(res.next()) {
					int id1=res.getInt("user_id");
					String name=res.getString("name");
					String userName=res.getString("userName");
					String password=res.getString("password");
					String email=res.getString("email");
					String phoneNumber=res.getString("phoneNumber");
					String address=res.getString("address");
					String role=res.getString("role");
					Timestamp date=res.getTimestamp("createDate");
					Timestamp loginDate=res.getTimestamp("lastLoginDate");
					
					user=new User(id1, name, userName, password, email, phoneNumber, address, role, null, null);
				}
				

				}
				
				 catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		     return user;

		
		
	}

}
