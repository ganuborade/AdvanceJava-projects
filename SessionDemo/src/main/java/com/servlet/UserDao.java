package com.servlet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDao {

	public UserBean login(String username, String pwd) {
		// TODO Auto-generated method stub
		UserBean ub=null;
		try
		{
			Connection con=DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from user1 where username=? and pwd=?");
			ps.setString(1, username);
			ps.setString(2, pwd);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				ub=new UserBean();
				ub.setUserid(rs.getInt(1));
				ub.setUsername(rs.getString(2));
				ub.setPwd(rs.getString(3));
				
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return ub;
	}

}
