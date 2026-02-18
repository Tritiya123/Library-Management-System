package com.conn;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	public static Connection getConnection() {
	
	Connection con = null;

	
	try {
	Class.forName(DBInfo.classpath);
	con =  DriverManager.getConnection(DBInfo.url,DBInfo.uName,DBInfo.password);
	}
	catch(Exception e)
	{
		System.out.println(e);
	}
     return con;
}
}