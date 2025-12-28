package com.LibraryManagement.LibraryManagement.Utilities;

import java.sql.Connection;
import java.sql.DriverManager;

import org.springframework.stereotype.Component;

@Component
public class UtilityFunctions {
	public Connection getConnection() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/pratice","root","S@tish@08");

		return con;
	}

}
