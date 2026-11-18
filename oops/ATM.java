package com.oops;



public class ATM {

	public static void main(String[] args) {
		AtmModel am=new AtmModel("sandeep", "ASDF12345678", 1234,2000);
		AtmInterface ac=new Atmcontroller();
		ac.deposit(1000);
		am.show();
		
	}

}
