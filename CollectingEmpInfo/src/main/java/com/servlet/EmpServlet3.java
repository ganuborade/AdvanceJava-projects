package com.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class EmpServlet3
 */
@WebServlet("/edu")
public class EmpServlet3 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out = response.getWriter();
		ServletContext ctx = request.getServletContext();
		
		//Data from servlet 1
		String eid=(String)ctx.getAttribute("eid");
		String ename=(String)ctx.getAttribute("ename");
		String desg=(String)ctx.getAttribute("desg");
	
		//Data from servlet 2
		String addr=(String)ctx.getAttribute("addr");
		String mailid=(String)ctx.getAttribute("mailid");
		Long phone=(Long)ctx.getAttribute("phone");
		
		
		out.println("Data from all pages");
		out.println("Emp id: "+eid);
		out.println("Emp name: "+ename);
		out.println("Emp Designation: "+desg);
		out.println("Address: "+addr);
		out.println("Mail Id: "+mailid);
		out.println("Phone no: "+phone);
		
		//present server data
		out.println("Collage name: "+request.getParameter("cname"));
		out.println("Department name: "+request.getParameter("dept"));
	}

}
