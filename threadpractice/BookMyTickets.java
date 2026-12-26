package com.threadpractice;

class Theater{
	int total_tickets=20;
	
	
	synchronized void bookTickets(int tickets,String name,String movieName) {
		if(0<tickets && tickets<=total_tickets) {
			System.out.println(tickets+" tickets booked to "+movieName +"movie  successfully to " + name+".");
			total_tickets-=tickets;
			System.out.println("Tickets remaining: "+total_tickets);
		}else {
			System.err.println("Sorry "+name+" Tickets are not Available/sold out ");
			System.err.println("Tickets Available: "+total_tickets);
		}
	}
}
 class Customer extends Thread{
	String customerName;
	String movieName;
	int tickets;
	Theater t;
	
	public Customer(String customerName,String movieName,int tickets,Theater t) {
		this.customerName=customerName;
		this.movieName=movieName;
		this.tickets=tickets;
		this.t=t;
	}
	
	@Override
	 public void run() {
		t.bookTickets(tickets, customerName, movieName);
		
	}
	

}
 public class BookMyTickets{
	 static Theater t=new Theater();
	 public static void main(String[] args) {
		Customer c1=new Customer("Sandeep", "KING", 4, t);
		c1.start();
		
		Customer c2=new Customer("Abhinay", "Avengers", 6, t);
		c2.start();
		
		Customer c3=new Customer("Vinod", "Rondu Akashalu", 4, t);
		c3.start();
		
		Customer c4=new Customer("Arjun", "Rondu Akashalu", 5, t);
		c4.start();
		
		Customer c5=new Customer("Varun", " KING", 3, t);
		c5.start();
	}
 }
