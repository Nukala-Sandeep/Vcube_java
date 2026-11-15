package com.jdbcpractice.controller;

import com.jdbcpractice.dao.Studentdao;
import com.jdbcpractice.dao.StudentdaoImp;
import com.jdbcpractice.model.Student;

public class StudentController {

	public static void main(String[] args) {
		Student s=new Student();
		Studentdao sd=new StudentdaoImp();
//		sd.getStudents();
//		sd.getStudentById(2);
		s.setSid(15);
		s.setSname("Naveen");
		s.setYOP(2025);
		s.setDeptId(5);
//		sd.insertStudent(s);
//		sd.getStudentById(13);
//		sd.deleteStudentById(13);
		sd.updateStudent(15, s);
		sd.getStudents();
		
		
	}

}
