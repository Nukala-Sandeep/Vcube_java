package com.CollectionsPractice;

import java.util.ArrayList;
import java.util.List;

public class LargestElementInArrayList {

	public static void main(String[] args) {
		List<Integer> num=new ArrayList<>();
		num.add(10);
		num.add(80);
		num.add(40);
		num.add(20);
		num.add(1, 30);
		num.add(1, 25);
		System.out.println(num);
		int max=0;
		int sec=0;
		for(Integer i:num) {
			if(i>max) {
				max=i;
			}
		}
		for(Integer i:num) {
			if(i>sec && i<max ) {
				sec=i;
			}
		}
		System.out.println("MaxElement: "+max+" , secondMax: "+sec);
	}

}
