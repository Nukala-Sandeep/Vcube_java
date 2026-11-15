package com.jdbcpractice.model;

public class Student {
 private int s_id;
 private String s_name;
 private int YOP;
 private int dept_id;
 
 public Student() {
	 
 }
 
public Student(int sid,String name,int yop,int dptid) {
	 this.s_id=sid;
	 this.s_name=name;
	 this.YOP=yop;
	 this.dept_id=dptid;
 }
 
  public void setSid(int s_id) {
	  this.s_id=s_id;
  }
  public int getSid() {
	  return s_id;
  }
  public void setSname(String s_name) {
	  this.s_name=s_name;
  }
  public String getSname() {
	  return s_name;
  }
  public void setYOP(int yop) {
	  this.YOP=yop;
  }
  public int getYOP() {
	  return YOP;
  }
  public void setDeptId(int deptid) {
	  this.dept_id=deptid;
  }
  public int getDeptId() {
	  return dept_id;
  }
  public String toString() {
	  return s_id+" : "+s_name+" : "+YOP+" : "+dept_id;
  }
  
}
