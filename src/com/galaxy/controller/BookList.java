
package com.galaxy.controller;

import java.util.*;
import java.sql.*;
import java.util.ArrayList;
import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.galaxy.paging.Paging;
import com.galaxy.vo.Book;

@WebServlet("/BookList.do")
public class BookList extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
		String code = null;
		String title = null;
		String writer = null;
		String tel = null;
		String email = null;
		
//		int currentPage = 1;
		int noOfRecords = 0;
//		int recordsPerPage = 5;
		
		// Paging calculation
		int currentPageNo = 1;					//Current Page
		int recordsPerPage = 3;		
				
		int price = 0;

		// lines == recordsPerPage
		if (request.getParameter("lines") != null) {
			recordsPerPage = Integer.parseInt(request.getParameter("lines"));
		}
		//paging.setRecordsPerPage(recordsPerPage);
		
		// "pages" = request.getParameter
		if (request.getParameter("pages") != null)
			currentPageNo = Integer.parseInt(request.getParameter("pages"));
		
		//paging.setCurrentPageNo(currentPageNo);
		// 페이징 객체 생성
		Paging paging = new Paging(currentPageNo, recordsPerPage);	
		
		
		
		//int offset = (paging.getCurrentPageNo() - 1) * paging.getRecordsPerPage();
		int offset = (paging.getCurrentPageNo() - 1) * paging.getRecordsPerPage();
		
		
//		System.out.println("currentPages : " + request.getParameter("currentPages"));
//		
//		if (request.getParameter("currentPages") != null)
//			currentPage = Integer.parseInt(request.getParameter("currentPages"));
		
		List<Book> bookList = new ArrayList<Book>();
		
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String url = "jdbc:mysql://localhost:3306/basicjsp";
		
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
		
		// SELECT * FROM goodsinfo ORDER BY code ASC LIMIT offset, recordsPerPage
		// 2page : offset = 3, 
		// int offset = (2page-1) * recordsPerPage = 1 * 3 = 3
//		int offset = (currentPage - 1) * recordsPerPage; 
		String sql = "SELECT * FROM goodsinfo ORDER BY code ASC LIMIT " + offset + ", " + recordsPerPage;
		System.out.println("sql : " + sql);
		
		try {
			rs = stmt.executeQuery(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			while (rs.next()) {
				Book book = new Book();
				
				book.setCode(rs.getInt("code"));
				
				title = rs.getString("title");
				book.setTitle(title);
				
				writer = rs.getString("writer");
				book.setWriter(writer);
				
				tel = rs.getString("tel");
				book.setTel(tel);
				
				email = rs.getString("email");
				book.setEmail(email);
				
				price = rs.getInt("price");
				book.setPrice(price);
				
				bookList.add(book);
				
				//total = total + 1;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// 총 레코드 갯수 구하기
		sql = "SELECT COUNT(*) FROM goodsinfo";
		System.out.println("sql : " + sql);
		
		try {
			rs = stmt.executeQuery(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		try {
			if (rs.next())
				noOfRecords = rs.getInt(1);

			System.out.println("noOfRecords : " + noOfRecords);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		try {
			rs.close();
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
		
//		int noOfPages = (int)Math.ceil(noOfRecords * 1.0 / recordsPerPage);
		// 데이터가 16개, 3 = 6개
		// 16 * 1.0 / 3 = 5.????
		// Math.ceil(5.3) = 6
		// 15개, 3 = 5
		// 15 * 1.0 / 3 = 5.0
		// 5
//		System.out.println("noOfPages : " + noOfPages);
		
		paging.setNumberOfRecords(noOfRecords);
		paging.makePaging();
		
		
		request.setAttribute("bookList", bookList);
//		request.setAttribute("noOfRecords", noOfRecords);
//		request.setAttribute("recordsPerPage", recordsPerPage);
//		request.setAttribute("currentPage", currentPage);
//		request.setAttribute("noOfPages", noOfPages);
		
		request.setAttribute("paging", paging);
		
//		RequestDispatcher dispatcher = request.getRequestDispatcher("BookList.jsp?total=" + total);
		RequestDispatcher dispatcher = request.getRequestDispatcher("BookList.jsp");
		dispatcher.forward(request, response);
	}
}
