package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/info")
public class UserServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String uid=req.getParameter("uid");
		String uname=req.getParameter("uname");
		String mailid=req.getParameter("mid");
		Long phone=Long.parseLong(req.getParameter("phno"));
		String gender=req.getParameter("gender");
		String course=req.getParameter("course");
		String hobby[]=req.getParameterValues("hobby");
		
		
		PrintWriter out=res.getWriter();
		res.setContentType("text/html");
		
		out.println("User Name: "+uid+"<br>");
		out.println("User Name: "+uname+"<br>");
		out.println("Mail id: "+mailid+"<br>");
		out.println("Phone Number: "+phone+"<br>");
		out.println("Gender: "+gender+"<br>");
		out.println("Course: "+course+"<br>");
		out.println("Hobbies: ");
		for(String e:hobby)
		{
			
			out.println(e+", ");
		}
	}

}
