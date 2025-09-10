package com.tap.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.tap.Daoimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;
import com.tap.Dao.RestaurantDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet("/home")
public class HomeServlet extends HttpServlet{
	
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		
		
			RestaurantDAO daoImpl = new RestaurantDAOImpl();
			
			List<Restaurant> allRes = daoImpl.getAllRes();
		
			for(Restaurant res: allRes) {
				System.out.println(res);
			}
			
			req.setAttribute("Restaurants", allRes);
			
			RequestDispatcher rq = req.getRequestDispatcher("restaurant.jsp");
			rq.forward(req, resp);
			
			
			
	}

}
