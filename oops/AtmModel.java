package com.oops;

public class AtmModel {
private double balance;
private String name;
private String accountNo;
private int pin;
AtmModel(){
	
}
AtmModel(String name,String accNo,int pin,double balance){
	this.name=name;
	this.accountNo=accNo;
	if(pin<=9999 && pin>=1000) {
	this.pin=pin;
	}else {
		System.out.println("invalid pin");
	}
	this.balance=balance;
}
void show() {
	System.out.println("Name: "+name);
	System.out.println("account No: "+accountNo);
	System.out.println("pin: "+pin);
	System.out.println("balance: "+balance);
	

}
public double getBalance() {
	return balance;
}
public void setBalance(double balance) {
	this.balance = balance;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAccountNo() {
	return accountNo;
}
public void setAccountNo(String accountNo) {
	this.accountNo = accountNo;
}
public int getPin() {
	return pin;
}
public void setPin(int pin) {
	this.pin = pin;
}

}
