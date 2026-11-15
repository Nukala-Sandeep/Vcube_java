package com.jdbcpractice.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Utility {
static Connection con=null;
public static Connection getConnection() {
	try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch77","root","root");
	
	}catch(Exception e) {
		System.out.println("Connection failed");
	}
	return con;
	
}
}
