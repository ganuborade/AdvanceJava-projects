package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bean.BookBean;
import com.dao.BookDao;

/**
 * Servlet implementation class BookServlet
 */
@WebServlet("/book")
public class AddNewBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//using HttpSession
		
		HttpSession session = request.getSession(false);//if session is live return that session other wise return dont reate new session
		if(session!=null)
		{
			String bcode = request.getParameter("bcode");
			String bname = request.getParameter("bname");
			String author = request.getParameter("author");
			double price=Double.parseDouble(request.getParameter("price"));
			int qty=Integer.parseInt(request.getParameter("qty"));
			
			BookBean bb=new BookBean();
			bb.setBcode(bcode);
			bb.setBname(bname);
			bb.setAuthor(author);
			bb.setPrice(price);
			bb.setQty(qty);
			
			int rowCount = new BookDao().insertBook(bb);
			if(rowCount>0)
			{
				
				request.setAttribute("msg", "Book Information stored successfully");
				
				request.getRequestDispatcher("book_store_success.jsp").forward(request, response);
			}
			else
			{
				request.setAttribute("msg", "Book Information Not stored Into database");
				
				request.getRequestDispatcher("book_store_failed.jsp").forward(request, response);
			}
		}
		else
		{
			request.setAttribute("msg", "Session expired...login again");
			request.getRequestDispatcher("admin_login.jsp").forward(request, response);
		}
		
		//using cookie
		
//		Cookie[] cookies = request.getCookies();
//		String adminName=null;
//		for(Cookie c:cookies)
//		{
//			String name = c.getName();
//			if(name.equals("adminName"))
//			{
//				adminName = c.getValue();
//			}
//			
//		}
//		if(adminName!=null)
//		{
//			
//		
//			String bcode = request.getParameter("bcode");
//			String bname = request.getParameter("bname");
//			String author = request.getParameter("author");
//			double price=Double.parseDouble(request.getParameter("price"));
//			int qty=Integer.parseInt(request.getParameter("qty"));
//			
//			BookBean bb=new BookBean();
//			bb.setBcode(bcode);
//			bb.setBname(bname);
//			bb.setAuthor(author);
//			bb.setPrice(price);
//			bb.setQty(qty);
//			
//			int rowCount = new BookDao().insertBook(bb);
//			if(rowCount>0)
//			{
//				request.setAttribute("adminName", adminName);
//				request.setAttribute("msg", "Book Information stored successfully");
//				
//				request.getRequestDispatcher("book_store_success.jsp").forward(request, response);
//			}
//			else
//			{
//				request.setAttribute("msg", "Book Information Not stored Into database");
//				
//				request.getRequestDispatcher("book_store_failed.jsp").forward(request, response);
//			}
//		
//		
//		}
//		else
//		{
//			request.setAttribute("msg", "Session expired...login again");
//			request.getRequestDispatcher("admin_login.jsp").forward(request, response);
//		}
				
	}

}
