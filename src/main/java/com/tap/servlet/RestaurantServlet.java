package com.tap.servlet;


import com.tap.Dao.RestaurantDAO;
import com.tap.Daoimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/restaurants")   // URL mapping
public class RestaurantServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO;

    @Override
    public void init() throws ServletException {
        restaurantDAO = new RestaurantDAOImpl(); // initialize your DAO
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Fetch all restaurants from DB
        List<Restaurant> restaurants = restaurantDAO.getAllRes();

        // Set it in request scope
        request.setAttribute("Restaurants", restaurants);

        // Forward to JSP (not redirect!)
        RequestDispatcher dispatcher = request.getRequestDispatcher("restaurant.jsp");
        dispatcher.forward(request, response);
    }
}

