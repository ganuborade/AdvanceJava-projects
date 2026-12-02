package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/student")
public class StudentInfo extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String sname = req.getParameter("sname");
        String mailid = req.getParameter("mid");
        String password = req.getParameter("password");
        int age = Integer.parseInt(req.getParameter("age"));
        String dob = req.getParameter("dob");
        String gender = req.getParameter("gender");
        String skills[] = req.getParameterValues("skills");
        String course = req.getParameter("course");
        String addr = req.getParameter("address");
        
        
        PrintWriter out=res.getWriter();  
        res.setContentType("text/html");
        
        out.println("Student Name: "+sname+"<br>");
        out.println("Mailid: "+mailid+"<br>");
        out.println("Password: "+password+"<br>");
        out.println("Age: "+age+"<br>");
        out.println("Date Of Birth: "+dob+"<br>");
        out.println("Gender: "+gender+"<br>");
        out.println("Skills: ");
        for(String h:skills)
        {
        	out.println(h+" ");
        	
        }
        out.println("<br>");
        out.println("Course: "+course+"<br>");
        out.println("Address: "+addr+"<br>");
	}
	

}
