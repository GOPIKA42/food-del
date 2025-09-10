package com.tap.servlet;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/placeOrderServlet")
public class PlaceOrderServlet extends HttpServlet {
	
	@Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String deliveryOption = request.getParameter("deliveryOption");
        String paymentMethod = request.getParameter("paymentMethod");

        // Here, save the order in the database (Orders table)

        // Clear cart from session
        request.getSession().removeAttribute("cart");

        // Redirect to success page
        response.sendRedirect("orderSuccess.jsp?delivery=" + deliveryOption + "&payment=" + paymentMethod);
    }
}

