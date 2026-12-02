package com.DBConnection;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;


public class DBConnection {

	private DBConnection() {}
	private static Connection con=null;
	public static Connection getConnection()
	{
		try {
			Properties p=new Properties();
			FileInputStream fis=new FileInputStream("F:\\ServletApplication_Batch_58\\FullStackProjectJSPServletJDBC\\src\\main\\java\\com\\servlet\\db.properties");
			p.load(fis);
			if(con==null)
			{
					Class.forName(p.getProperty("oracle_driver"));
					con=DriverManager.getConnection(p.getProperty("oracle_url"),p.getProperty("oracle_username"),p.getProperty("oracle_password"));
				
			}
			else
			{
				return con;
			}
		}		
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}
}
