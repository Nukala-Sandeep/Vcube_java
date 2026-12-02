package com.loops;

import java.util.Arrays;

public class RotationalArrayTgh {
	static void rotation() {
		int[] arr= {1,2,3,4,5,6};
		int n=3;
		while(n-->0) {
			int last=arr[arr.length-1];
			for(int i=arr.length-1;i>0;i--) {
				arr[i]=arr[i-1];
			}
			arr[0]=last;
		}
		System.out.println(Arrays.toString(arr));
	}
	static void textPattern() {
		String text="AABAACAADAABAABA";
		String pattern="AABA";
		for(int i=0;i<text.length();i++){
			int start=i;
			int end=start+3;
			if(end<text.length()) {
				String pat="";
				for(int j=start;j<=end;j++) {
					pat+=text.charAt(j);
				}
				
				if(pattern.equalsIgnoreCase(pat)) {
					
					System.out.print(start+" ");
				}
			}else {
				break;
			}
			
		}
	}
	static void uniqueElements() {

	    String text = "aabcbcdbca";

	    String largest = "";

	    for (int i = 0; i < text.length(); i++) {

	        String temp = "";

	        for (int j = i; j < text.length(); j++) {

	            char ch = text.charAt(j);

	            if (temp.indexOf(ch) != -1) {
	                break;
	            }

	            temp += ch;

	            if (temp.length() > largest.length()) {
	                largest = temp;
	            }
	        }
	    }

	    System.out.println("Largest unique series: " + largest);
	    System.out.println("Length: " + largest.length());
	}
	static int numCount(){
		int[] a= {3,3,4,3,2,4,3,2,5,4,3,1};
		int countlength=0;
		
		for(int i=0;i<a.length;i++) {
			int count=1;
			boolean bol=false;
			for(int k=0;k<i;k++) {
				if(a[i]==a[k]) {
					bol=true;
					break;
				}
			}
			if(bol) {
				continue;
			}
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					count++;
				}
			}
			countlength++;
			System.out.println(a[i]+" - "+count);
		}
		return countlength;
	}
	
	static void remDuplicates() {
		int[] a= {3,5,4,3,2,4,3,2,5,4,5,1};
		
		int j=0;
		for(int i=0;i<a.length;i++) {
			boolean bool=false;
			for(int k=0;k<i;k++) {
				if(a[k]==a[i]) {
					bool=true;
					break;
				}
			}
			if(bool) {
				continue;
			}
			
			System.out.print(a[i]+" ");
		}
		
	}
	static boolean primenum(int n) {
		boolean bool=true;
		if(n<2) {
			return false;
		}
		for(int i=2;i<n/2;i++) {
			if(n%i==0) {
				bool=false;
			}
		}
		return bool;
	}
	
	static void primeFactors(int n) {
		
		if(n<=1) {
			System.out.println(n+ " do not have positive prime factors");
		}else {
			int temp=n;
			while(temp>=2) {
			for(int i=2;i<=temp;i++) {
				
				if(temp%i==0) {
					temp=temp/i;
					System.out.print(i+" ");
					break;
				}
			}
		}}
	}
	
	static void secondLargest() {

		int[] a = { 10, 25, 5, 40, 30, 40, 20 };

		int max = a[0];
		int secmax = a[0];
		int n=3;
		while (n-- > 0) {
			for (int i = 0; i < a.length; i++) {
				if (a[i] > max) {
					max = a[i];
				}
			}
			for(int j=0;j<a.length;j++) {
				if(a[j]==max) {
					a[j]=Integer.MIN_VALUE;
				}
				
				
			}
			secmax=max;
			max=0;

			
		}
		System.out.println(secmax);
	}

	public static void main(String[] args) {

		secondLargest();
	}

}
