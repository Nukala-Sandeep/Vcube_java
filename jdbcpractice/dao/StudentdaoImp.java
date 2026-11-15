package com.jdbcpractice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbcpractice.model.Student;

public class StudentdaoImp implements Studentdao {
Connection con=null;
String status="fail";
	@Override
	public void getStudents() {
		try {
		con=Utility.getConnection();
		PreparedStatement ps=con.prepareStatement("select * from Student");
		ResultSet rs=ps.executeQuery();
		
		while(rs.next()) {
			System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3)+":"+rs.getInt(4));
		}
		}catch(Exception e){
			System.out.println(e);
		}
		
	}

	@Override
	public String getStudentById(int s_id) {
		try {
		con=Utility.getConnection();
		PreparedStatement ps=con.prepareStatement("select * from Student where s_id=?");
		ps.setInt(1, s_id);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			status="success";
			System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3)+":"+rs.getInt(4));
		}
		}catch(Exception e) {
			System.out.println(e);
		}
		return status;
		
	}

	@Override
	public String updateStudent(int s_id, Student s) {
		try {
			con=Utility.getConnection();
			String st=this.getStudentById(s_id);
			if(st.equals("success")) {
				PreparedStatement ps=con.prepareStatement("update student set s_name=?,YOP=?,dept_id=? where s_id=?");
				ps.setString(1,s.getSname());
				ps.setInt(2, s.getYOP());
				ps.setInt(3, s.getDeptId());
				ps.setInt(4, s_id);
				int n=ps.executeUpdate();
				
				if(n>0) {
					status="success";
				}
			}
			
			}catch(Exception e) {
				System.out.println(e);
			}
			return status;

		
		
	}

	@Override
	public String deleteStudentById(int s_id) {
		try {
			con=Utility.getConnection();
			PreparedStatement ps=con.prepareStatement("delete from student where s_id=?");
			ps.setInt(1, s_id);
			int n=ps.executeUpdate();
			if(n>0) {
				status="success";
				System.out.println(n+" :row(s) effected.");
			}else {
				System.out.println("Student not deleted.");
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public String insertStudent(Student s) {
		try {
			con=Utility.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?,?)");
			ps.setInt(1, s.getSid());
			ps.setString(2, s.getSname());
			ps.setInt(3, s.getYOP());
			ps.setInt(4, s.getDeptId());
			int rs=ps.executeUpdate();
			if(rs>0) {
				status="success";
				System.out.println(rs+" :row(s) effected.");
			}
			else {
				System.out.println("Student is not inserted.");
			}
			}catch(Exception e) {
				System.out.println(e);
			}
		return status;
	}

}
