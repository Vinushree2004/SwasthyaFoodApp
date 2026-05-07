package com.foodapp;
import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {
			try {
			String email = request.getParameter("email");
			String password = request.getParameter("password");
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(
			"SELECT * FROM users WHERE email=? AND password=?"
					);
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			if(rs.next()){
			HttpSession session = request.getSession();
			session.setAttribute("userId", rs.getInt("id"));
			response.sendRedirect("dashboard.html");
			}
			else{
			response.getWriter().println("Invalid Email or Password");
			}
			}catch(Exception e){
			e.printStackTrace();
			}
	  }		
}
