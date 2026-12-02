package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Palindrome
 */
@WebServlet("/palindrome")
public class Palindrome extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int num =Integer.parseInt(request.getParameter("number"));
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		int temp=num;
		int rev=0;
		while(temp!=0)
		{
			int ld=temp%10;
			rev=rev*10+ld;
			temp=temp/10;
		}
		if(rev==num)
		{
			out.println(num+" is palindrome");
		}
		else
		{
			out.println(num+" is not palindrome");
		}
		
		RequestDispatcher rd = request.getRequestDispatcher("input.html");
		rd.include(request, response);
	}

}
