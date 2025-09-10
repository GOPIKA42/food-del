package com.tap.servlet;

import java.io.IOException;

import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;
import com.tap.Dao.MenuDAO;
import com.tap.Daoimpl.MenuDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet{
	
//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		 HttpSession session = req.getSession();
//		    Cart cart = (Cart) session.getAttribute("cart");
//
//		    if (cart == null) {
//		        cart = new Cart();
//		        session.setAttribute("cart", cart);
//		    }
//
//		    String restaurantIdParam = req.getParameter("restaurantId");
//		    if (restaurantIdParam != null) {
//		        session.setAttribute("restaurantId", Integer.parseInt(restaurantIdParam));
//		    }
//
//		    String action = req.getParameter("action");
//		    
//		    try {
//		        if ("add".equals(action)) {
//		            addItemToCart(req, cart);
//		        } else if ("update".equals(action)) {
//		            updateCartItem(req, cart);
//		        } else if ("remove".equals(action)) {
//		            removeItemFromCart(req, cart);
//		        }
//		    } catch (Exception e) {
//		        e.printStackTrace();
//		    }
//
//		    resp.sendRedirect("cart.jsp");
//	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    HttpSession session = request.getSession();
	    Cart cart = (Cart) session.getAttribute("cart");

	    Integer currentRestaurantID = (Integer) session.getAttribute("restaurantId");
	    
	    int newRestaurantID = -1;
	    try {
	        newRestaurantID = Integer.parseInt(request.getParameter("restaurantId"));
	    } catch (NumberFormatException e) {
	        System.err.println("Invalid restaurantId param");
	    }


	    if (cart == null || currentRestaurantID == null || currentRestaurantID != newRestaurantID) {
	        cart = new Cart();
	        session.setAttribute("cart", cart);
	        session.setAttribute("restaurantId", newRestaurantID);
	    }

	    String restaurantIdParam = request.getParameter("restaurantId");
	    Integer currentRestaurantId = (Integer) session.getAttribute("restaurantId");

	    if (restaurantIdParam != null) {
	        int newRestaurantId = Integer.parseInt(restaurantIdParam);
	        if (currentRestaurantId == null || !currentRestaurantId.equals(newRestaurantId)) {
	            cart = new Cart();
	            session.setAttribute("cart", cart);
	            session.setAttribute("restaurantId", newRestaurantId);
	        }
	    }

	    String action = request.getParameter("action");

	    try {
	        if ("add".equals(action)) {
	            addItemToCart(request, cart);
	        } else if ("update".equals(action)) {
	            updateCartItem(request, cart);
	        } else if ("remove".equals(action)) {
	            removeItemFromCart(request, cart);
	        }

	        // If it's an AJAX request, send 200 OK
	        if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
	            response.setStatus(HttpServletResponse.SC_OK);
	        } else {
	            response.sendRedirect("cart.jsp");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	    }
	}

	private void addItemToCart(HttpServletRequest request, Cart cart) throws ClassNotFoundException {
	    int itemId = Integer.parseInt(request.getParameter("itemId"));
	    int quantity = Integer.parseInt(request.getParameter("quantity"));

	    MenuDAO menuDAO = new MenuDAOImpl();
	    Menu menuItem = menuDAO.getMenu(itemId);

	    System.out.println("The menu in Cart Servlet: " + menuItem);

	    if (menuItem != null) {
	        CartItem item = new CartItem(
	            menuItem.getId(),
	            menuItem.getRestaurantId(),
	            menuItem.getName(),
	            quantity,
	            menuItem.getPrice()
	        );

	        cart.addItemToCart(item);
	    }
	}
	
	private void updateCartItem(HttpServletRequest request, Cart cart) {
	    int itemId = Integer.parseInt(request.getParameter("itemId"));
	    int quantity = Integer.parseInt(request.getParameter("quantity"));
	    cart.updateCartItem(itemId, quantity);
	}

	private void removeItemFromCart(HttpServletRequest request, Cart cart) {
	    int itemId = Integer.parseInt(request.getParameter("itemId"));
	    cart.deleteCartItem(itemId);
	}


}