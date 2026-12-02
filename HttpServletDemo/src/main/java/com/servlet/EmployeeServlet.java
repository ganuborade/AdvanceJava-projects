package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet("/employee")
public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private String string;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String empid = request.getParameter("id");
		String ename = request.getParameter("name");
		String dept= request.getParameter("dept");
		String desg = request.getParameter("desg");
		double salary=Double.parseDouble(request.getParameter("salary"));
		String mailid = request.getParameter("email");
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		out.println("Employee Details<br>");
		out.println("Employee Id: "+empid+"<br>");
		out.println("Employee Name: "+ename+"<br>");
		out.println("Department: "+dept+"<br>");
		out.println("Designation: "+desg+"<br>");
		out.println("Salary : "+salary+"<br>");
		out.println("MailId: "+mailid+"<br>");
	}

}
