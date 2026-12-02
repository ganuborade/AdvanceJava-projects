package com.servlet;

import java.io.IOException;

import com.bean.BookBean;
import com.dao.BookDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/editServlet")
public class EditServlet extends HttpServlet {
	

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session!=null)
		{
			String bcode = request.getParameter("bcode");
			
			BookBean bean=new BookDao().getBookById(bcode);
			
			if(bean!=null)
			{
				request.setAttribute("bean", bean);
				request.getRequestDispatcher("edit.jsp").forward(request, response);
			}
			
		}
		else
		{
			request.setAttribute("msg", "Session expired...login again");
			request.getRequestDispatcher("admin_login.jsp").forward(request, response);
		}
		
		
	}

}
