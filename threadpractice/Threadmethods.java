package com.threadpractice;



public class Threadmethods extends Thread{
	
	Hello h;
	public Threadmethods(Hello h) {
		this.h=h;
	}
	
	@Override
	public void run() {
		Thread.currentThread().setName("run-method");
		System.out.println(Thread.currentThread());
//		Thread.yield(); //gives priority to other thread to execute first,but not guaranteed.
		
		for(int i=20;i<=30;i++) {
//			try {
//				Thread.sleep(1000);
//			} catch (InterruptedException e) {
//				e.printStackTrace();
//			}
			if(i==25) {
				try {
					h.join();
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
			
			System.out.println("Run called "+i);
		}
		
		
		
	}

	public static void main(String[] args)   {
		Hello h=new Hello();
		Threadmethods tm=new Threadmethods(h);
		
		
		System.out.println("Main method Started");
		Thread.currentThread().setName("main-method");
		Thread.currentThread().setPriority(MIN_PRIORITY);
//		tm.setDaemon(true);
		
		
		System.out.println(Thread.currentThread());
		
		
		tm.start();
		h.start();
		for(int i=0;i<=10;i++) {
			
			System.out.println("Main method called "+i);
		}
		System.out.println("Main method ended");
		
	}
	

}
