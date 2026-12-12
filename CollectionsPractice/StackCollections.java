package com.CollectionsPractice;

import java.util.Queue;
import java.util.Stack;
import java.util.concurrent.ConcurrentLinkedQueue;

public class StackCollections {

	public static void main(String[] args) {
		Stack<String> names=new Stack<>();
		names.push("sandeep");
		names.add("vineesh");
		names.push("anil");
		names.add(0,"vinod");
		names.addLast("asdf");
		System.out.println(names.peek());
		names.pop();
		names.push("suresh");
		System.out.println(names);
		
		
		Queue<String> name2=new ConcurrentLinkedQueue<>();
		name2.addAll(names);
		name2.add("bhuvanesh");
		System.out.println(name2);
		
	}

}
