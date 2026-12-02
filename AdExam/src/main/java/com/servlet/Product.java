package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Product
 */
@WebServlet("/product")
public class Product extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String pcode = request.getParameter("pcode");
		String pname = request.getParameter("pname");
		double price=Double.parseDouble(request.getParameter("price"));
		int qty=Integer.parseInt(request.getParameter("qty"));
		double dis=Double.parseDouble(request.getParameter("dis"));
		
		double total=price*qty;
		double disAmt=total*dis/100;
		double finalBill=total-disAmt;
		
		request.setAttribute("pcode", pcode);
		request.setAttribute("pname", pname);
		request.setAttribute("price", price);
		request.setAttribute("qty", qty);
		request.setAttribute("dis", dis);
		request.setAttribute("total", total);
		request.setAttribute("disAmt", disAmt);
		request.setAttribute("finalBill", finalBill);
		
		request.getRequestDispatcher("output2.jsp").forward(request, response);
		
		
	}

}
