package com.exception;

import java.util.Scanner;

public class ExceptionHandelingAssign {

	public static void main(String[] args) {

		try {
			int[] arr= {};
			int sum=0;
			for(int i=0;i<arr.length;i++) {
				sum+=arr[i];
			}
			double avg=sum/arr.length;
			System.out.println("Average: "+avg);
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("********************************************\n");
		try {
			int[] arr= {20,30,40};
			System.out.println(arr[3]);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("********************************************\n");
		try {
			String name="Sandeep";
			System.out.println(name.charAt(7));
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("********************************************\n");
		try {
			String[] name= {null};
			System.out.println(name[0]);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("********************************************\n");
		try {
			Scanner sc=new Scanner(System.in);
			int[] marks=new int[2] ;
			marks[0]=20;
			System.out.println("Enter std marks: ");
			marks[1]=sc.nextInt();
			System.out.println(marks[0]);
			System.out.println(marks[2]);
			sc.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
