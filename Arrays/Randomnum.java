package com.Arrays;

import java.util.Random;
import java.util.Scanner;

public class Randomnum {
	static void rules() {
		System.out.println("RULES:");
		System.out.println("1)You need to enter a number between 1 to 10.");
		System.out.println("2)If you guss the correct number with in three tries you win .");
		System.out.println("3)If you didnot guss the number with in three tries you loose.");
	}

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Random rand=new Random();
	int a=rand.nextInt(1,10);
	System.out.println("Welcome to gussing number game  -_-");
	rules();
	int i=1;
	while(i<4) {
		System.out.println("\nPlease enter the number between 1 to 10: ");
		int n=sc.nextInt();
		if(n>0 && n<11) {
			if(n==a) {
				System.out.println("You win { ^_^ } [ *_* ]  ( *_* )");
				break;
			}else if(i==3){
				System.out.println("Better luck next game!!");
				System.out.println("The number is : "+a);
			}else {
				System.out.println("wrong guss try again ( *~* ) ");
			}
			
			i++;
			
		}else {
			System.out.println("you entered invalid number.");
		}
	}
		System.out.println("Thankyou for playing Gussing number game .Hope you will return again.");
	}

}
