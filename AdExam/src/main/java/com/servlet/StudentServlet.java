package com.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String sid = request.getParameter("sid");
		String course = request.getParameter("course");
		String marks = request.getParameter("marks");
		
		
		
		request.setAttribute("sid", sid);
		request.setAttribute("course", course);
		request.setAttribute("marks", marks);
		
		request.getRequestDispatcher("output.jsp").forward(request, response);
	}

}
