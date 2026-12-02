package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Main
 */
@WebServlet("/check")
public class Main extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String type = request.getParameter("btn");
		if(type.equalsIgnoreCase("prime"))
		{
			RequestDispatcher rd = request.getRequestDispatcher("/prime");
			rd.forward(request, response);
		}
		else if(type.equalsIgnoreCase("factorial"))
		{
			RequestDispatcher rd = request.getRequestDispatcher("/factorial");
			rd.forward(request, response);
		}
		else if(type.equalsIgnoreCase("armstrong"))
		{
			RequestDispatcher rd = request.getRequestDispatcher("/armstrong");
			rd.forward(request, response);
		}
		else 
		{
			RequestDispatcher rd = request.getRequestDispatcher("/palindrome");
			rd.forward(request, response);
		}
		
	}

}
