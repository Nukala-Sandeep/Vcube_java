package com.CollectionsPractice;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class ListVsArrayList {

	public static void main(String[] args) {
		List<Integer> num=new ArrayList<>();
		num.add(10);
		num.addFirst(5);
		num.add(2, 20);
		num.addLast(30);
		System.out.println(num);
		
		List<Integer> num2=new LinkedList<>();
		num2.add(40);
		num2.add(50);
		num2.add(1, 45);
		num2.addAll(num);
		num2.remove(4);
		System.out.println(num2);
		
		Collection<Integer> roll=new ArrayList<>();
		roll.add(60);
		roll.add(70);
		roll.add(80);
		roll.addAll(num);
		int n=roll.size();
		System.out.println(roll);
		System.out.println(n);
		
	}

}
