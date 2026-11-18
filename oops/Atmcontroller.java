package com.oops;

import java.util.Scanner;

public class Atmcontroller implements AtmInterface {
	AtmModel a=new AtmModel();
	
	@Override
	public double deposit(double amount) {
		
		a.setBalance(a.getBalance()+amount);
		return a.getBalance();
		
	}

	@Override
	public double withdraw(double amount) {
		a.setBalance(a.getBalance()-amount);
		return a.getBalance();
		
	}

	@Override
	public double checkBalance() {
		
		return a.getBalance();
	}

	@Override
	public String changePin(AtmModel am) {
		Scanner sc=new Scanner(System.in);
		String status="fail";
		System.out.println("Enter your four digit  current pin: ");
		int p=sc.nextInt();
		if(p==am.getPin() && p<=9999 && p>=1000) {
			
			System.out.println("Enter your new four digit pin: ");
			int newpin=sc.nextInt();
			if(newpin<10000 && newpin>=1000) {
				am.setPin(newpin);
				status="success";
			}else {
				System.out.println("invalid pin");
			}
			
		}else {
			System.out.println("wrong pin");
		}
		return status;
	}

	
	

}
