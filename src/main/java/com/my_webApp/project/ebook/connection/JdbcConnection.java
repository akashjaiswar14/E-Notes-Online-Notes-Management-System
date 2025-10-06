package com.my_webApp.project.ebook.connection;

import java.sql.Connection;
import java.sql.DriverManager;

import com.mysql.cj.jdbc.Driver;

public class JdbcConnection {

	public static Connection getConnectionToDB() {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
			String url = "jdbc:mysql://localhost:3306/e_book_project";
			String username = "root";
			String password = "akashjaiswar_14";
			
			return DriverManager.getConnection(url, username, password);
			
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
