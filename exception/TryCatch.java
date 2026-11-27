package com.exception;

import java.util.Arrays;
abstract class A{
	int x=10;
	abstract int calculate();
	int result=calculate();
	A(){
		System.out.println(result);
	}
}
class B extends A{
	int x=20;
	int calculate() {
		return x*2;
	}
}

public class TryCatch {

	public static void main(String[] args) {
		
//		A obj=new B();
//		System.out.println(obj.calculate());

		int[][] a= {{1,2},{3,4}};
		int[][]b=a;
		b[0]=new int[] {10,20};
		a[1][0]=99;
		System.out.println(a);
		System.out.println(b);
	}

}
