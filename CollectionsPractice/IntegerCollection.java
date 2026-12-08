package com.CollectionsPractice;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class IntegerCollection {

	public static void main(String[] args) {
		Collection<Integer> num=new ArrayList<>();
		for(int i=10;i<30;i++) {
			if(i%4==0) {
				num.add(i);
			}
			
		}
		System.out.println(num);
		
		Collection<String> names=new ArrayList<>();
		names.add("Sandeep");
		names.add("Suresh");
		names.add("Vinod");
		names.add("Anil");
		names.add("Vishal");
		names.add("Venky");
		System.out.println(names);
		
		
		List<String> names2=new LinkedList<>();
		names2.add("Sandeep");
		names2.add("Suresh");
		names2.add("Vinod");
		names2.add("Anil");
		names2.add("Vishal");
		names2.add("Venky");
		System.out.println(names2.reversed());
		System.out.println(names2.contains("Anil"));

	}
	

}
