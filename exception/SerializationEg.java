package com.exception;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable{
	private static final long SerialVersionUID=1L;
	String stdName="Sandeep";
	transient String password="Sandeep@1";
	
}
public class SerializationEg {

	public static void main(String[] args) throws IOException{
		System.out.println("Start");
		Student s=new Student();
		File f=new File("./Student1.ser");
		FileOutputStream fos=new FileOutputStream(f);
		try (ObjectOutputStream oos=new ObjectOutputStream(fos)){
			oos.writeObject(s);
			System.out.println("End");
		}
	}
}
