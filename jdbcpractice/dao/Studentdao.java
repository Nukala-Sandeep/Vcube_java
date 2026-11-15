package com.jdbcpractice.dao;

import com.jdbcpractice.model.Student;

public interface Studentdao {
	public abstract void getStudents();
	public abstract String getStudentById(int s_id);
	public abstract String updateStudent(int s_id,Student s);
	public abstract String deleteStudentById(int s_id);
	public abstract String insertStudent(Student s);

}
