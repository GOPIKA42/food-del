package com.tap.servlet;


import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.tap.util.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String userName = req.getParameter("userName");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String phone = req.getParameter("phoneNumber");
        String address = req.getParameter("address");

        try {
            Connection conn = DBconnection.getConnection();
            PreparedStatement check = conn.prepareStatement("SELECT user_id FROM user WHERE email = ?");
            check.setString(1, email);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                req.setAttribute("error", "Email already registered.");
                req.getRequestDispatcher("register.html").forward(req, resp);
                return;
            }

            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO user (name, userName, email, password, phoneNumber, address, role, createDate) " +
                "VALUES (?, ?, ?, ?, ?, ?, 'customer', NOW())");

            ps.setString(1, name);
            ps.setString(2, userName);
            ps.setString(3, email);
            ps.setString(4, password); // Again: hash in real use
            ps.setString(5, phone);
            ps.setString(6, address);

            ps.executeUpdate();

            resp.sendRedirect("login.html");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500);
        }
    }
}

