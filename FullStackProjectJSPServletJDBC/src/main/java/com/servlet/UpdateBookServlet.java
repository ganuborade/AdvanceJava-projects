package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.dao.BookDao;


@WebServlet("/edit")
public class UpdateBookServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		double newPrice =Double.parseDouble(request.getParameter("price"));
		int newQty =Integer.parseInt(request.getParameter("qty"));
		
		String bcode = request.getParameter("bcode");
		
		int k=new BookDao().updateBook(newPrice,newQty,bcode);
		if(k>0)
		{
			
			request.setAttribute("msg", "Book Information Updtaed Successfully ");
			request.getRequestDispatcher("book_update_success.jsp").forward(request, response);
			
		}
		else
		{
			request.setAttribute("msg", "Book Information is Not Updated");
			
			request.getRequestDispatcher("book_update_failed.jsp").forward(request, response);
		}
	}

}
