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
@WebServlet("/salary")
public class EmpDetails implements Servlet
{

	 @Override
	    public void init(ServletConfig config) throws ServletException {
	        System.out.println("Employee Salary Servlet Initialized");
	    }

	    @Override
	    public void service(ServletRequest request, ServletResponse response)
	            throws ServletException, IOException {

	        // Set response content type
	        response.setContentType("text/html");

	        // Get PrintWriter
	        PrintWriter out = response.getWriter();

	        // Read form values using getParameter()
	        String employeeId = request.getParameter("eid");
	        String employeeName = request.getParameter("ename");

	        double basicSalary =
	                Double.parseDouble(request.getParameter("basic"));

	        // Calculate HRA = 20% of Basic Salary
	        double hra = basicSalary * 0.20;

	        // Calculate DA = 10% of Basic Salary
	        double da = basicSalary * 0.10;

	        // Calculate Gross Salary
	        double grossSalary = basicSalary + hra + da;

	        // Calculate PF = 12% of Basic Salary
	        double pf = basicSalary * 0.12;

	        // Calculate Net Salary
	        double netSalary = grossSalary - pf;

		
		
		
	        out.println("<h2>Employee Salary Details</h2>");

	        out.println("Employee ID : " + employeeId + "<br>");
	        out.println("Employee Name : " + employeeName + "<br>");
	        out.println("Basic Salary : " + basicSalary + "<br>");
	        out.println("HRA : " + hra + "<br>");
	        out.println("DA : " + da + "<br>");
	        out.println("Gross Salary : " + grossSalary + "<br>");
	        out.println("PF : " + pf + "<br>");
	        out.println("Net Salary : " + netSalary + "<br>");
	        
	     
		
		
		
	
	}

	    @Override
	    public void destroy() {
	        System.out.println("Employee Salary Servlet Destroyed");
	    }

	    @Override
	    public ServletConfig getServletConfig() {
	        return null;
	    }

	    @Override
	    public String getServletInfo() {
	        return "Employee Salary Calculator Servlet";
	    }
	
}
