package com.threadpractice;

class Hello extends Thread{
	@Override
	public  void run() {
		System.out.println(Thread.currentThread());
		for(int i=21;i<=30;i++) {
			System.out.println("Hello "+i);
		}
		
	}
}
class Greeting extends Thread implements Runnable{
	@Override
	public  void run() {
		System.out.println(Thread.currentThread());
		for(int i=31;i<=40;i++) {
			System.out.println("Greeting "+i);
		}
		
	}
}
public class CreateThread extends Thread{
	
		@Override
		public  void run() {
			System.out.println(Thread.currentThread());
			for(int i=11;i<=20;i++) {
				System.out.println("Run "+i);
			}
			
		}
	
	public static void main(String[] args) {
		CreateThread c=new CreateThread();
		Hello h=new Hello();
		Greeting g=new Greeting();
		System.out.println("main method started");
		System.out.println(Thread.currentThread());
		c.start();
		h.start();
		g.start();;
		for(int i=1;i<=10;i++) {
		System.out.println("Main Thread "+i);	
		}
		System.out.println("main method ended");
		

	}

}
