package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class demoClass
 */
@WebServlet("/course")
public class demoClass extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String cid = request.getParameter("cid");
		String cname = request.getParameter("cname");
		String duration = request.getParameter("duration");
		double fee =Double.parseDouble(request.getParameter("fee"));
		String mode = request.getParameter("mode");
		String trainer = request.getParameter("trainer");
		
		
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		out.println("<h2 style='color:blue;margin-left:50;'>Course Details</h2>");
		out.println("<table border='1' cellpadding='10'>");

		out.println("<tr>");
		out.println("<th>Course Id</th>");
		out.println("<td>" + cid + "</td>");
		out.println("</tr>");

		out.println("<tr>");
		out.println("<th>Course Name</th>");
		out.println("<td>" + cname + "</td>");
		out.println("</tr>");

		out.println("<tr>");
		out.println("<th>Course Duration</th>");
		out.println("<td>" + duration + "</td>");
		out.println("</tr>");

		out.println("<tr>");
		out.println("<th>Course Fee</th>");
		out.println("<td>" + fee + "</td>");
		out.println("</tr>");

		out.println("<tr>");
		out.println("<th>Course Mode</th>");
		out.println("<td>" + mode + "</td>");
		out.println("</tr>");

		out.println("<tr>");
		out.println("<th>Course Trainer</th>");
		out.println("<td>" + trainer + "</td>");
		out.println("</tr>");

		out.println("</table>");
	}

}
