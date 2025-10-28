package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtility {
	
	private static final String url="jdbc:mysql://localhost:3306/employeedetails";
	
	private static final String username="root";
	
	private static final String password="pratham";
	
	
	public static Connection dbConnection() {
		Connection connection=null;
		
		
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
	 connection=DriverManager.getConnection(url,username,password);
		
		}catch( ClassNotFoundException | SQLException e) {
			
			System.out.println("Exception Occured "+e.getMessage());
		}
		
		return connection;
		
	}
	

}
