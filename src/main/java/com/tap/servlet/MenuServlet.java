package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.Daoimpl.MenuDAOImpl;
import com.tap.model.Menu;
import com.tap.Dao.MenuDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		int resId = Integer.parseInt(req.getParameter("restaurantId"));
		MenuDAO menuDAOImpl = new MenuDAOImpl();
		
		List<Menu> list = menuDAOImpl.getMenuByRestaurantId(resId);
		
		for (Menu menu : list) {
			
			System.out.println(menu);
		}
		
		req.setAttribute("list", list);
		
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		
		rd.forward(req, resp);
		
	}
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        int restaurantId = Integer.parseInt(req.getParameter("restaurantId")); // optional

	        MenuDAO menuDao = new MenuDAOImpl();
	        List<Menu> menuList = menuDao.getMenuByRestaurantId(restaurantId); // or however you load menus

	        req.setAttribute("list", menuList);
	        req.setAttribute("restaurantId", restaurantId);

	        req.getRequestDispatcher("menu.jsp").forward(req, resp);
	    }
	
}
