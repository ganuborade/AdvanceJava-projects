package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.bean.AdminBean;
import com.dao.AdminDao;

@WebServlet("/login")
public class AdminLoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String aname = request.getParameter("name");
		String pwd = request.getParameter("pwd");
		
		
		AdminBean abean=new AdminDao().login(aname,pwd);
		if(abean!=null)
		{
			
			request.setAttribute("msg", "Admin Login Successfully Welcome "+aname);
			request.getRequestDispatcher("index.jsp").forward(request, response);
			
		}
		else
		{
			request.setAttribute("msg", "Invalid Admin Name or Password ");
			request.getRequestDispatcher("login_failed.jsp").forward(request, response);
		}	
			
		
	}

}
