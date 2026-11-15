package com.jdbcpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcExample {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch77", "root", "root");
			
			PreparedStatement ps=con.prepareStatement("Select * from student where YOP=?");
			ps.setInt(1, 2026);
			ResultSet rs=ps.executeQuery();
			
//			Statement st=con.createStatement();
//			ResultSet rs=st.executeQuery("Select * from student");
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3)+":"+rs.getInt(4));
			}
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}
