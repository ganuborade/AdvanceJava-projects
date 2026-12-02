package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/emp")
public class EmpServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String eid = request.getParameter("eid");
		String ename = request.getParameter("ename");
		double bsal=Double.parseDouble(request.getParameter("bsal"));
		int yoe=Integer.parseInt(request.getParameter("yoe"));
		
		request.setAttribute("eid", eid);
		request.setAttribute("ename", ename);
		request.setAttribute("bsal", bsal);
		request.setAttribute("yoe", yoe);
		
		request.getRequestDispatcher("emp.jsp").forward(request, response);
		
		
	}

}
