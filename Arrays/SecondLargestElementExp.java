package com.Arrays;

public class SecondLargestElementExp {

	public static void main(String[] args) {
	int[] arr={ 16, 20, 5, 8, 30, 15};
		
		int max=Integer.MIN_VALUE; 
		
		
		int sl=Integer.MIN_VALUE; 
		
		
		for(int i=0;i<arr.length;i++){ 
		
			 if(arr[i]>max){  
				 sl=max;
				max=arr[i];
			 }else if(arr[i]>sl && arr[i]<max){
					sl=arr[i];
				}
		}
		 if(sl==Integer.MIN_VALUE) {
			 System.out.println("Second largest element doesnot exist");
		 }else {
			 System.out.println("Second largest element is : "+sl+" \nmax: "+max);
		 }
		 
		
	}

}
