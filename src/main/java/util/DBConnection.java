package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	private static final String url = "jdbc:mysql://localhost:3306/pulse360_hrms";
	private static final String userName = "root";
	private static final String password = "";
	
	public static Connection getConnetion() throws Exception {
		
			
		return DriverManager.getConnection(url, userName, password);
		
	}
 

}
