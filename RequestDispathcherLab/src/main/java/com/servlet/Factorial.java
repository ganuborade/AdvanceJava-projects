package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigInteger;

/**
 * Servlet implementation class Factorial
 */
@WebServlet("/factorial")
public class Factorial extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int num =Integer.parseInt(request.getParameter("number"));
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		BigInteger fact=BigInteger.ONE;
		for(int i=1;i<=num;i++)
		{
			fact=fact.multiply(BigInteger.valueOf(i));
		}
		
		out.println("Factorial of "+num+" is :"+fact);
		
		RequestDispatcher rd = request.getRequestDispatcher("input.html");
		rd.include(request, response);
	}

}
