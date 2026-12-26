package com.java8Features;

@FunctionalInterface
interface In1{
	public abstract void hello();
	default void welcome() {
		System.out.println("Welcome");
	};
}
interface In2{
	int add(int a,int b);
}
abstract class Abs{
	public abstract void hello();
	public abstract void welcome();
	
}
public class LamdaExpressions {

	public static void main(String[] args) {
		In1 i1=()->System.out.println("Hello");
		i1.hello();
		
		
		Abs a1=new Abs(){
			

			@Override
			public void welcome() {
				System.out.println("Welcome to Abstract class .");
				
			}

			@Override
			public void hello() {
				System.out.println("Hello from Abstract class.");
				
			}
		};
		i1.welcome();
		a1.hello();
		a1.welcome();
		
		In2 i2=(a,b)->{return a+b;};
		System.out.println("Sum: "+i2.add(10, 20));
	}

}
