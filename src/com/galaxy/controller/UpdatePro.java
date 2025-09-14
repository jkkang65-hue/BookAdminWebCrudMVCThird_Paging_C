package com.galaxy.controller;

import java.sql.*;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Update.do")
public class UpdatePro extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=utf-8"); 
//		
//		PrintWriter out = response.getWriter();
		
		String code = request.getParameter("code");
		String title = request.getParameter("title");
		String writer = request.getParameter("writer");
		String tel = request.getParameter("tel");
		String email = request.getParameter("email");
		int price = Integer.parseInt(request.getParameter("price"));
		
		System.out.println("updatepro.java > email : " + email);
		
		Connection conn = null;
		Statement stmt = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String url = "jdbc:mysql://localhost:3306/basicjsp?useUnicode=true&characterEncoding=utf8";
		//useUnicode=true&characterEncoding=utf8" <- 이거 db주소 뒤에 안붙이면 jsp 화면에서 한글 깨짐
		//db.gmcc.go.kr 도메인 네임을 사용하는 것이 IP 주소를 직접 사용하는 것보다 시간이 더 경과하기 때문에(DNS 서버를 거치기 때문)IP 주소를 직접 입력 권장
		
		try {
			conn = DriverManager.getConnection(url, "jspid", "jsppass");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			stmt = conn.createStatement();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String sql = String.format("UPDATE goodsinfo SET title = '%s', writer = '%s', tel = '%s', email = '%s', price = '%d' WHERE code = '%s' " ,  title, writer, tel, email, price, code);
		
		try {
			stmt.executeUpdate(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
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
		
//		response.sendRedirect("http://localhost:8080/BookAdminWebCrudMVCThird_Paging_B/BookList.do");
		//위 소스는 하드코딩이므로 아래소스 권장
		response.sendRedirect("BookList.do");
	}

}
