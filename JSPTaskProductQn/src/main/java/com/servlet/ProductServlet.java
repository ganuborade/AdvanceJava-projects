package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String pid = request.getParameter("pid");
		String pname = request.getParameter("pname");
		double price=Double.parseDouble(request.getParameter("price"));
		int qnt=Integer.parseInt(request.getParameter("qnt"));
		
		double total=price*qnt;
		request.setAttribute("total", total);
		
		request.setAttribute("pid", pid);
		request.setAttribute("pname", pname);
		request.setAttribute("price", price);
		request.setAttribute("qnt", qnt);
		
		request.getRequestDispatcher("product.jsp").forward(request, response);
		
		
	}

}
