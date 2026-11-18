package com.Arrays;

public class KthLargestElement {

	public static void main(String[] args) {
		int[] arr= {4,5,7,1,3};
		int k=2;
		int max=0;
		int kth=0;
		int smax=0;
		while(k-->0) {
			for(int i=0;i<arr.length;i++) {
				
				if(arr[i]>max ) {
					max=arr[i];
				}
			
				
			}
			
			
			kth=max;
			max=0;
			System.out.println("max: "+max);
			System.out.println("kth: "+kth);
			
			
			
			
			
		}
		

	}

}
