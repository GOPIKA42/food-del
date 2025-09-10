package com.tap.servlet;

import java.io.IOException;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.tap.model.User;
import com.tap.util.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Connection conn = DBconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM user WHERE email = ? AND password = ?");
            ps.setString(1, email);
            ps.setString(2, password); // In production, compare hashed passwords

            ResultSet rs = ps.executeQuery();
            User user = new User();

            if (rs.next()) {
                HttpSession session = req.getSession();
                session.setAttribute("userId", rs.getInt("user_id"));
                session.setAttribute("userName", rs.getString("userName"));
                session.setAttribute("email", rs.getString("email"));
                session.setAttribute("userAddress", user.getAdress());


                // Update last login date
                PreparedStatement updateLogin = conn.prepareStatement(
                    "UPDATE user SET lastLoginDate = NOW() WHERE user_id = ?");
                updateLogin.setInt(1, rs.getInt("user_id"));
                updateLogin.executeUpdate();

                resp.sendRedirect("home");
            } else {
                req.setAttribute("error", "Invalid credentials");
                req.getRequestDispatcher("login.html").forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500);
        }
    }
}
