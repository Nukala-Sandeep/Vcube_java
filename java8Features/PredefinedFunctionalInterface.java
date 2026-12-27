package com.java8Features;

import java.util.function.Function;
import java.util.function.Predicate;

public class PredefinedFunctionalInterface {

	public static void main(String[] args) {
		Predicate<String> name=(s)->s.length()>10;
		System.out.println(name.test("Hello i am sandeep."));
		
		Predicate<Integer> num=(n)->n%2==0;
		System.out.println("num is even: "+num.test(20));
		
		Function<Integer,Integer> sqr=(n)->n*n;
		System.out.println(sqr.apply(23));

	}

}
