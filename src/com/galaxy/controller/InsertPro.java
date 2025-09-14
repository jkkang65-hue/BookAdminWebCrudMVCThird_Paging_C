package com.galaxy.controller;

import java.sql.*;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/InsertPro.do")
public class InsertPro extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=utf-8");
		
		//이거 위에 2개랑 아래 url뒤에 붙은거 안해주면 ?로 한글이 표시
//		String code = request.getParameter("code");
		String title = request.getParameter("title");
		String writer = request.getParameter("writer");
		String tel = request.getParameter("tel");
		String email = request.getParameter("email");
		int price = Integer.parseInt(request.getParameter("price"));

		Connection conn = null;
		//Statement stmt = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String url = "jdbc:mysql://localhost:3306/basicjsp?useUnicode=true&characterEncoding=utf8";
		// ?뒤에 붙은거 안해주면 jsp화면에서 ???로 한글이 표시됨
		
		try {
			conn = DriverManager.getConnection(url, "jspid", "jsppass");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		// 보안에 안전한 코드
		String query = "INSERT INTO goodsinfo (title, writer, tel, email, price) VALUES (?, ?, ?, ?, ?)";
		
		try {
			//stmt = conn.createStatement();
			stmt = conn.prepareStatement(query);
			
			stmt.setString(1, title);
			stmt.setString(2, writer);
			stmt.setString(3, tel);
			stmt.setString(4, email);
			stmt.setInt(5, price);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// 보안에 취약한 코드; 사용하지 말것
		//String sql = String.format("INSERT INTO goodsinfo (title, writer, tel, price) VALUES('%s', '%s', '%s', %d)", 
		//								title, writer, tel, price);

		
		
		//String.format 사용할 시 VALUES뒤에는''로 감싸야함
		//String.format("%s %s %d", title, writer, price);
		
		System.out.println("query : " + query);

		try {
			//stmt.executeUpdate(query);
			stmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.print("Insert.pro 71 성공 :");

		try {
			stmt.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	//	System.out.println("인서트 성공");
		
//		response.sendRedirect("http://localhost:8080/BookAdminWebCrudMVCThird_Paging_B/BookList.do");
		//하드코딩 하지말 것 - 위의 경우 프로젝트 명을 구체적으로 작성했기 때문에 나중에 수작업으로 변경해야 한다. , localhost:8080 같은 경우도 URL로 나중에 수작업으로 변경해줘야한다.
		response.sendRedirect("BookList.do");
	
	}

}
