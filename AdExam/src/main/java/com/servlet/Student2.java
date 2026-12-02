package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Student2
 */
@WebServlet("/student2")
public class Student2 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String sid = request.getParameter("sid");
		String sname = request.getParameter("sname");
		double s1=Double.parseDouble(request.getParameter("s1"));
		double s2=Double.parseDouble(request.getParameter("s2"));
		double s3=Double.parseDouble(request.getParameter("s3"));
		
		double totalmarks=s1+s2+s3;
		double avg=totalmarks/3;
		String grade;
		
		if(avg>85&&avg<100)
		{
			grade="A";
		}
		else if(avg>75&&avg<85)
		{
			grade="B";
		}
		else if(avg>65&&avg<75)
		{
			grade="C";
		}
		else if(avg>35&&avg<65)
		{
			grade="D";
		}
		else
		{
			grade="F";
		}
		
		request.setAttribute("sid", sid);
		request.setAttribute("sname", sname);
		request.setAttribute("s1", s1);
		request.setAttribute("s2", s2);
		request.setAttribute("s3", s3);
		request.setAttribute("totalmarks", totalmarks);
		request.setAttribute("avg", avg);
		request.setAttribute("grade", grade);
		
		request.getRequestDispatcher("output3.jsp").forward(request, response);
	}

}
