package com.exception;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserializationEg {

	public static void main(String[] args) throws IOException, ClassNotFoundException{
		File f=new File("C:\\Users\\nukala sandeep\\git\\javalearning\\myfirstproject/src/com/exception/Student1.ser");
		FileInputStream fos=new FileInputStream(f);
		ObjectInputStream oos=new ObjectInputStream(fos);
			Student s=(Student)oos.readObject();
			System.out.println(s.stdName); 
			System.out.println(s.password);

	}

}
