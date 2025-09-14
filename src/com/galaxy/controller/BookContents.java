package com.galaxy.controller;

import java.sql.*;
import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BookContents.do")
public class BookContents extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String code = request.getParameter("code");
		String title, writer, tel, email;
		int price;
		
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		String url = "jdbc:mysql://localhost:3306/basicjsp";
		
		try {
			conn = DriverManager.getConnection(url, "jspid", "jsppass");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	
		try {
			stmt = conn.createStatement();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		String sql = "SELECT * FROM goodsinfo WHERE code = '" + code + "';";
		
		try {
			rs = stmt.executeQuery(sql);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		try {
			if(rs.next()) {
				
				code = rs.getString("code");
				request.setAttribute("code", code); //request.setAttribute(객체명, 객체); 일케 하면 jsp에서 객체명을 이용해서 객체를 받을 수 있다.
				
				title = rs.getString("title");
				request.setAttribute("title", title);
				
				writer = rs.getString("writer");
				request.setAttribute("writer", writer);
				
				tel= rs.getString("tel");
				request.setAttribute("tel", tel);
				
				email = rs.getString("email");
				request.setAttribute("email", email);
				
				price = rs.getInt("price");
				request.setAttribute("price", price);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		try {
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		try {
			stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("BookContents.jsp");
		dispatcher.forward(request, response);
	}

}
