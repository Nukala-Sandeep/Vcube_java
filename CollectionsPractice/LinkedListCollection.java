package com.CollectionsPractice;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;


public class LinkedListCollection {

	public static void main(String[] args) {
		List<Integer> l=new LinkedList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(2, 25);
		
		Iterator<Integer> itr = l.iterator();

		while (itr.hasNext()) {
		    System.out.println(itr.next());
		}

		List<Integer> l2=new Vector<>();
		l2.add(10);
		l2.add(20);
		l2.add(30);
		l2.add(2, 25);
		l2.addFirst(5);
		System.out.println(l2);
		
	}

}
