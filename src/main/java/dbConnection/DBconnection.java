package dbConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {
	static Connection conn;
	public static Connection getConnection()
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/empleave",
					"root",
					"root");
			/*
			 * if(conn!=null) { System.out.print("databse connected succesfully"); } else {
			 * System.out.print("some problem occured"); }
			 */
		}
			catch (Exception e) {

	            System.out.println("Database connection failed");
	            e.printStackTrace();
		}
			return conn;
		
	}

}
