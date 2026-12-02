package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class CalServlet
 */
@WebServlet("/cal")
public class CalServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		String symbol = request.getParameter("btn");
		if(symbol.equals("+"))
		{
			RequestDispatcher rd = request.getRequestDispatcher("/add");
			rd.forward(request,response);
		}
		else if(symbol.equals("-"))
		{
			RequestDispatcher rd = request.getRequestDispatcher("/sub");
			rd.forward(request,response);
		}
		else if(symbol.equals("/"))
		{
			RequestDispatcher rd = request.getRequestDispatcher("/div");
			rd.forward(request,response);
		}
		else 
		{
			RequestDispatcher rd = request.getRequestDispatcher("/mul");
			rd.forward(request,response);
		}
		
	}

}
