package com.servlet;

import java.io.IOException;

import com.bean.AdminBean;
import com.dao.AdminDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class AdminLoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String aname = request.getParameter("name");
		String pwd = request.getParameter("pwd");
		
		
		AdminBean abean=new AdminDao().login(aname,pwd);
		if(abean!=null)
		{
			//creating session using HttpSession interface
			HttpSession session = request.getSession();
			session.setAttribute("name", aname);
			
			
			//creating new cookie using Cookie interface
//			Cookie ck=new Cookie("adminName",aname);
//			ck.setMaxAge(60*60);
//			response.addCookie(ck);
			request.setAttribute("bean",abean);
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
