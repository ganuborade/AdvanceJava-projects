package com.servlet;

import java.io.IOException;

import com.dao.BookDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/deleteServlet")
public class DeleteBook extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session!=null)
		{
			String bcode = request.getParameter("bcode");
			
			int k=new BookDao().deleteBook(bcode);
			if(k>0)
			{
				
				request.setAttribute("msg", "Book having "+bcode+" Book Code is Deleted Successfully ");
				request.getRequestDispatcher("delete_book_success.jsp").forward(request, response);
				
			}
			else
			{
				request.setAttribute("msg", "Book having "+bcode+" Book Code is Not Deleted ");
				
				request.getRequestDispatcher("delete_book_failed.jsp").forward(request, response);
			}
		}
		else
		{
			request.setAttribute("msg", "Session expired...login again");
			request.getRequestDispatcher("admin_login.jsp").forward(request, response);
		}
		
	
	}

}
