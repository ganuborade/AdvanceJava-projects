package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Servlet1
 */
@WebServlet("/s_info")
public class Servlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    // 1. Get parameters from the HTML form
	    String sid = request.getParameter("sid");
	    String sname = request.getParameter("sname");
	    
	    // 2. FIX: Use hardcoded String keys ("sid" and "sname")
	    request.setAttribute("sid", sid);
	    request.setAttribute("sname", sname);
	    
	    // 3. Forward to JSP
	    request.getRequestDispatcher("student.jsp").forward(request, response);
	}


}
