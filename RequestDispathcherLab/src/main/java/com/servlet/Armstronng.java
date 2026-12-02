package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


/**
 * Servlet implementation class Armstronng
 */
@WebServlet("/armstrong")
public class Armstronng extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int num =Integer.parseInt(request.getParameter("number"));
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		int count=0;
		int temp=num;
		while(temp!=0)
		{
			count++;
			temp=temp/10;
		}
		
		int sum=0;
		temp=num;
		
		while(temp!=0)
		{
			int ld=temp%10;
			int prod=1;
			
			for(int i=1;i<=count;i++)
			{
				prod=prod*ld;
			}
			sum=sum+prod;
			temp=temp/10;
		}
		if(sum==num)
		{
			
			out.println(num+" is Armstrong");
		}
		else
		{
			out.println(num+" is not a Armstrong");
		}
		
		RequestDispatcher rd = request.getRequestDispatcher("input.html");
		rd.include(request, response);
	}

}
