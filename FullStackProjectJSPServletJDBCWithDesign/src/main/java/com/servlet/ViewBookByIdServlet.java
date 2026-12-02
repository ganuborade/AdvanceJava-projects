package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.bean.BookBean;
import com.dao.BookDao;

/**
 * Servlet implementation class BookServlet2
 */
@WebServlet("/getbyid")
public class ViewBookByIdServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String bCode = request.getParameter("bCode");
		
		BookBean bean = new BookDao().getBookById(bCode);
		try {
			if(bean!=null)
			{
				request.setAttribute("bean", bean);
				request.setAttribute("msg", "Book Information Successfully retrive from database");
				request.getRequestDispatcher("view_book_success.jsp").forward(request, response);
				
			}
			else
			{
				request.setAttribute("msg", "Book Information is Not Available with Book Code: "+bCode);
				
				request.getRequestDispatcher("view_book_failed.jsp").forward(request, response);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}
