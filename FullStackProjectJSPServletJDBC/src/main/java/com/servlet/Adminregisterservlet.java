package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.bean.AdminBean;
import com.dao.AdminDao;


@WebServlet("/register")
public class Adminregisterservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String aname = request.getParameter("aname");
		String pwd = request.getParameter("pwd");
		String fname = request.getParameter("fname");
		String lname = request.getParameter("lname");
		String mailid = request.getParameter("mailid");
		long phone=Long.parseLong(request.getParameter("phone"));
		
		
		
		AdminBean ab=new AdminBean();
		ab.setAname(aname);
		ab.setPwd(pwd);
		ab.setFname(fname);
		ab.setLname(lname);
		ab.setMailid(mailid);
		ab.setPhone(phone);
		
		int k=new AdminDao().register(ab);
		if(k>0)
		{
			
			request.setAttribute("msg", "Admin Register Successfully ");
			request.getRequestDispatcher("admin_login.jsp").forward(request, response);
			
		}
		else
		{
			request.setAttribute("msg", "Admin Register Not Successfully ");
			
			request.getRequestDispatcher("admin_login_failed.jsp").forward(request, response);
		}
	}

}
