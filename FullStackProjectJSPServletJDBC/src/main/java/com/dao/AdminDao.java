package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.DBConnection.DBConnection;
import com.bean.AdminBean;

public class AdminDao {

	public int register(AdminBean ab)
	{
		int k=0;
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into admin58 values(?,?,?,?,?,?)");
			
			ps.setString(1, ab.getAname());
			ps.setString(2, ab.getPwd());
			ps.setString(3, ab.getFname());
			ps.setString(4, ab.getLname());
			ps.setString(5, ab.getMailid());
			ps.setLong(6, ab.getPhone());
			
			k=ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return k;
	}
	
	public AdminBean login(String aname,String pwd)
	{
		AdminBean ab=null;
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from admin58 where aname=? and pwd=?");
			
			ps.setString(1,aname);
			ps.setString(2, pwd);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				ab=new AdminBean();
				ab.getAname();
				ab.getPwd();
				ab.getFname();
				ab.getLname();
				ab.getMailid();
				ab.getPhone();
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return ab;
	}
}
