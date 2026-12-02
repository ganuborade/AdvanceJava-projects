package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.dao.BookDao;


@WebServlet("/delete")
public class DeleteBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String code = request.getParameter("code");
		int k=new BookDao().deleteBook(code);
		if(k>0)
		{
			
			request.setAttribute("msg", "Book having "+code+" Book Code is Deleted Successfully ");
			request.getRequestDispatcher("delete_book_success.jsp").forward(request, response);
			
		}
		else
		{
			request.setAttribute("msg", "Book having "+code+" Book Code is Not Deleted ");
			
			request.getRequestDispatcher("delete_book_failed.jsp").forward(request, response);
		}
	}

}
