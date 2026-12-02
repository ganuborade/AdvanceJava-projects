package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.DBConnection.DBConnection;
import com.bean.BookBean;

public class BookDao {


	public int insertBook(BookBean bb) {
		// TODO Auto-generated method stub
		int k=0;
		try {
			Connection con=DBConnection.getConnection();
			PreparedStatement pstmt = con.prepareStatement("insert into bookdetails values(?,?,?,?,?)");
			
			pstmt.setString(1, bb.getBcode());
			pstmt.setString(2, bb.getBname());
			pstmt.setString(3, bb.getAuthor());
			pstmt.setDouble(4, bb.getPrice());
			pstmt.setInt(5, bb.getQty());
			
			k=pstmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return k;
	}
	
	
	public BookBean getBookById(String code)
	{
		BookBean bean=null;
		
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement pstmt = con.prepareStatement("select * from bookdetails where bcode=?");
			
			pstmt.setString(1,code);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
			{
				bean =new BookBean(rs.getString(1),rs.getString(2),rs.getString(3),rs.getDouble(4),rs.getInt(5));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return bean;
	}


	public List<BookBean> viewAllBooks() {
		// TODO Auto-generated method stub
		List<BookBean> list=new ArrayList<>();
		
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement pstmt = con.prepareStatement("select * from bookdetails");
			
			ResultSet rs = pstmt.executeQuery();
			while(rs.next())
			{
				BookBean bean =new BookBean(rs.getString(1),rs.getString(2),rs.getString(3),rs.getDouble(4),rs.getInt(5));
				list.add(bean);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return list;
		
		
	}
	
	
	public int updateBook(double newPrice,int newQty,String code)
	{
		int k=0;
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("update bookdetails set price=? , qty=? where bcode=?");
			
			ps.setDouble(1, newPrice);
			ps.setInt(2, newQty);
			ps.setString(3, code);
			
			k=ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return k;
	}


	public int deleteBook(String code) {
		
		int k=0;
		
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("delete from bookdetails where bcode=?");
			
			ps.setString(1, code);
			
			k=ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return k;
		
		
	}

}
