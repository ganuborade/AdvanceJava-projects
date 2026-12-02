package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/add")
public class Additionservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
//		response.getWriter().append("Served at: ").append(request.getContextPath());//sir removed
		
		int num1 =Integer.parseInt(request.getParameter("first"));
		int num2 =Integer.parseInt(request.getParameter("second"));
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		out.println("Addition of "+num1+" and "+num2+" :"+(num1+num2));
		
		RequestDispatcher rd = request.getRequestDispatcher("input.html");
		rd.include(request, response);
	}

}
