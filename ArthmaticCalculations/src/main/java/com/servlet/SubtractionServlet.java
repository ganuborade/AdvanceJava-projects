package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class SubtractionServlet
 */
@WebServlet("/sub")
public class SubtractionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int num1 =Integer.parseInt(request.getParameter("first"));
		int num2 =Integer.parseInt(request.getParameter("second"));
		response.setContentType("text/html"); 
		
		PrintWriter out = response.getWriter();
		
		out.println("Substraction of "+num1+" and "+num2+" :"+(num1-num2));
	}

}
