package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class ProductInfo
 */
@WebServlet("/product")
public class ProductInfo extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		String pid = request.getParameter("id");
		String pname = request.getParameter("name");
		String category= request.getParameter("cate");
		double price =Double.parseDouble(request.getParameter("price"));
		int qantity=Integer.parseInt(request.getParameter("qnt"));
		String brand = request.getParameter("brand");
		
		double total=price*qantity;
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
	
		
		out.println("Product Details:<br>");
		out.println("Product Id: "+pid+"<br>");
		out.println("Product Name: "+pname+"<br>");
		out.println("category: "+category+"<br>");
		out.println("Price: "+price+"<br>");
		out.println("Qantity : "+qantity+"<br>");
		out.println("Brand: "+brand+"<br><br>");
		out.println("Total price: "+total+"<br>");
		
	}

}
