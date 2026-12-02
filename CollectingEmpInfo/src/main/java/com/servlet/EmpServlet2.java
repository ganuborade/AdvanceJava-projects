package com.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/contact")
public class EmpServlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ServletContext ctx = request.getServletContext();
		
		String addr = request.getParameter("addr");
		String mailid = request.getParameter("mailid");
		Long phone=Long.parseLong(request.getParameter("phone"));
		
		ctx.setAttribute("addr", addr);
		ctx.setAttribute("mailid", mailid);
		ctx.setAttribute("phone", phone);
		
		request.getRequestDispatcher("emp_education.html").forward(request, response);
		

		
	}

}
