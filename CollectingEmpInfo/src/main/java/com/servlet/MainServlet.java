package com.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class MainServlet
 */
@WebServlet("/emp1")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		ServletContext ctx = request.getServletContext();
		String eid = request.getParameter("eid");
		String ename = request.getParameter("ename");
		String desg = request.getParameter("desg");
		
		ctx.setAttribute("eid", eid);
		ctx.setAttribute("ename", ename);
		ctx.setAttribute("desg", desg);
		
		
		request.getRequestDispatcher("emp_contact.html").forward(request, response);
		
	}

}
