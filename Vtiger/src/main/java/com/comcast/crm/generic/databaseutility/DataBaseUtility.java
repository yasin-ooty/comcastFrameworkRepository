package com.comcast.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseUtility {
	Connection con=null;
	public void getDbConnection(String url,String username,String password)throws SQLException {
		
		try {
		//Driver driver=new Driver();
		//DriverManager.registerDriver(driver);
		 con = DriverManager.getConnection(url,username,password);
		}catch(Exception e) {
			
		}
	}
	
	public void closeDbConnection() throws SQLException {
		con.close(); 
	}
	
	
	
	
	
	
	
	
	
}
