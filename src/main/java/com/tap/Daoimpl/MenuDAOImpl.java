package com.tap.Daoimpl;


import java.util.*;

import com.tap.Dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;

public class MenuDAOImpl implements MenuDAO {

    private static final String SELECT_ALL = "SELECT * FROM menu";
    private static final String SELECT_BY_ID = "SELECT * FROM menu WHERE id = ?";
    private static final String INSERT = "INSERT INTO menu (id, restaurantId, name, description, price, category, isAvailable, image) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE = "UPDATE menu SET restaurantId=?, name=?, description=?, price=?, category=?, isAvailable=?, image=? WHERE id=?";
    private static final String DELETE = "DELETE FROM menu WHERE id = ?";
    private static final String SELECT_BY_RESTAURANT_ID = "SELECT * FROM menu WHERE restaurantId = ?";


    @Override
    public List<Menu> getAllMenu() {
        List<Menu> menus = new ArrayList<>();
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                menus.add(extractMenuFromResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menus;
    }

    @Override
    public void addMenu(Menu menu) {
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {

            ps.setInt(1, menu.getId());
            ps.setInt(2, menu.getRestaurantId());
            ps.setString(3, menu.getName());
            ps.setString(4, menu.getDescription());
            ps.setBigDecimal(5, menu.getPrice());
            ps.setString(6, menu.getCategory());
            ps.setBoolean(7, menu.isAvailable());
            ps.setString(7, menu.getImage());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateMenu(Menu menu) {
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {

        	  ps.setInt(1, menu.getRestaurantId());
              ps.setString(2, menu.getName());
              ps.setString(3, menu.getDescription());
              ps.setBigDecimal(4, menu.getPrice());
              ps.setString(5, menu.getCategory());
              ps.setBoolean(6, menu.isAvailable());
              ps.setString(7, menu.getImage());
              ps.setInt(8, menu.getId());
           

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean deleteMenu(int id) {
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Menu getMenu(int id) {
        Menu menu = null;
        try (Connection conn = DBconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                menu = extractMenuFromResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menu;
    }

    private Menu extractMenuFromResultSet(ResultSet rs) throws SQLException {
        return new Menu(
                rs.getInt("id"),
                rs.getInt("restaurantId"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getBigDecimal("price"),
                rs.getString("category"),
                rs.getBoolean("isAvailable"),
                rs.getString("image")
        );
    }

	@Override
	public List<Menu> getMenuByRestaurantId(int restaurantId) {
		List<Menu> menuList = new ArrayList<>();

	    try (Connection conn = DBconnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(SELECT_BY_RESTAURANT_ID)) {

	        ps.setInt(1, restaurantId);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            menuList.add(extractMenuFromResultSet(rs));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return menuList;
	}
}
