package com.nit.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class db_util {

	private  final static String url="jdbc:mysql://localhost:3306/sm_db_pb";
	private	final static String user_name="root";
	private final static String password="1234";
	
	static Connection conn;
		public static Connection getConnection() throws ClassNotFoundException, SQLException
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
		 conn	=DriverManager.getConnection(url, user_name,password);
		return conn;
		}
}
