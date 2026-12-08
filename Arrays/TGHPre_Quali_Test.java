package com.Arrays;

import java.util.Scanner;

public class TGHPre_Quali_Test {
	static boolean isPalindrome(int n) {
		boolean status = false;
		int temp = n;
		int temp2 = n;
		int count = 0;
		int sum = 0;
		while (temp > 0) {
			temp = temp / 10;
			count++;
		}
		while (temp2 > 0) {
			int r = temp2 % 10;
			sum += (int) Math.pow(r, count);
			temp2 = temp2 / 10;
		}
		if (sum == n) {
			status = true;
		}
		return status;
	}

	static int reverse(int a) {
		int sum = 0;
		while (a > 0) {
			int r = a % 10;
			sum = sum * 10 + r;

			a = a / 10;
		}
		return sum;
	}

	static int maxdif(int[] a) {
		int maxdif = 0;
		int dif = 0;
		int n = a.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				if (a[j] < a[i]) {
					continue;
				} else {
					dif = a[j] - a[i];
					if (dif > maxdif) {
						maxdif = dif;
					}
				}
			}
		}
		return maxdif;
	}
	static String longestSubstring(String str) {
		String palindrome = "";
		int strt = 0;
		int end = str.length() - 1;
		while (strt < end) {
			if(palindrome.length()>(end-strt)) {
				break;
			}
			String pld = "";
			for (int i = strt; i < str.length(); i++) {
				pld += str.charAt(i);
				if(pld.length()<2) {
					continue;
				}
				

				String left = "";
				String right = "";
				if (pld.length() % 2 != 0) {
					
					
					for (int j = 0; j < (pld.length() / 2); j++) {
						left += pld.charAt(j);
						
						
					}
					for (int k = pld.length() - 1; k > pld.length() / 2; k--) {
						right += pld.charAt(k);
						
						

					}
				}else if (pld.length() % 2 == 0) {
					
					for (int j = 0; j <(pld.length() / 2); j++) {
						left += pld.charAt(j);
						
						
					}
					for (int k = pld.length() - 1; k >= pld.length() / 2; k--) {
						right += pld.charAt(k);
						
						
					}
				}
				
				if (left.equals(right) && !left.isEmpty()  && pld.length() > palindrome.length()) {
					palindrome = pld;
					
					
				}
				

			}
			System.out.println("palindrome: "+ palindrome);
			System.out.println();
			
			strt++;
		}
		return palindrome;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter String: ");
		String str = "AAbbcbba";
		
		String longpalinSubstring=longestSubstring(str);
		System.out.println(longpalinSubstring);
		
		sc.close();

	}

}
