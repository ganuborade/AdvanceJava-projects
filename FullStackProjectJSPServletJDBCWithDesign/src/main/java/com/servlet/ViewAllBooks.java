package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.bean.BookBean;
import com.dao.BookDao;

/**
 * Servlet implementation class ViewAllBooks
 */
@WebServlet("/viewAllBooks")
public class ViewAllBooks extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		List<BookBean> listOfBooks = new BookDao().viewAllBooks();
		
		if(listOfBooks!=null)
		{
			request.setAttribute("listOfBooks", listOfBooks);
			request.setAttribute("msg", "Book Information Successfully retrive from database");
			request.getRequestDispatcher("list_of_book_success.jsp").forward(request, response);
		}
		else
		{
			request.setAttribute("msg", "Book Information Not retrive from database");
			request.getRequestDispatcher("list_of_books_failed.jsp").forward(request, response);
		}
	}

}
