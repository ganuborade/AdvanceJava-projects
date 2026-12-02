package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		UserBean bean=new UserDao().login(request.getParameter("username"),request.getParameter("pwd"));
		if(bean!=null)
		{
			Cookie ck1=new Cookie("username",bean.getUsername());
//			Cookie ck2=new Cookie("pwd",bean.getPwd());
			ck1.setMaxAge(60*60);//60*60=3600 sec so 1 hour(persistence cookie)
//			ck2.setMaxAge(60*60);
//			ck1.setMaxAge(-1);// non persistence cookie
			response.addCookie(ck1);
//			response.addCookie(ck2);
			request.setAttribute("msg", "login success "+bean.getUsername());
			request.getRequestDispatcher("login_success.jsp").forward(request, response);
			
			
		}
		else
		{
			request.setAttribute("msg", "login failed "+bean.getUsername());
			request.getRequestDispatcher("login_failed.jsp").forward(request, response);
		}
	}

}
