package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
//import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/display")
public class DisplayServlet implements Servlet
{

	 ServletConfig arg0;

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("DisplayServlet.destroy()");
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return arg0;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return "Display data from";
	}

	@Override
	public void init(ServletConfig arg0) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("DisplayServlet.init()");
		this.arg0=arg0;
	}

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
//		ServletContext servletContext = arg0.getServletContext();
		System.out.println("DisplayServlet.service()");
		PrintWriter pw=arg1.getWriter();
		
		String uId=arg0.getParameter("userId");
		String uName=arg0.getParameter("uName");
		String adrs=arg0.getParameter("adrs");
		Long phNo =Long.parseLong(arg0.getParameter("phNo"));
		
		arg1.setContentType("text/html");
		pw.println("User id: "+uId);
		pw.println("User name: "+uName);
		pw.println("Address: "+adrs);
		pw.println("Phone Number: "+phNo);
	
	}

	
}
