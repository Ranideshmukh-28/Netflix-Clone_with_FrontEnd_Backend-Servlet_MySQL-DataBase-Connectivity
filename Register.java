package com.profilepage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/userregistration")
public class Register extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	String fullname = req.getParameter("fullname");
	String email = req.getParameter("email");
	String password = req.getParameter("password");
	String confirm = req.getParameter("confirm");
	
	PrintWriter out = resp.getWriter();
	
    try {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/netflix", "root", "2807");
		PreparedStatement ps = c.prepareStatement("insert into registration(fullname, email, password, confirm)" + "VALUES(?,?,?,?)");
		
		ps.setString(1, fullname);
		ps.setString(2, email);
		ps.setString(3, password);
		ps.setString(4, confirm);
		
		int rs = ps.executeUpdate();

		
		if(rs > 0) { 
			
			resp.sendRedirect("signin.html");
		}
		else {
			
			resp.sendRedirect("userregistration.html");
		}
		c.close();
		}
	catch(Exception e) {
		out.println("Error = " +  e.getMessage());
	}
	}

}


