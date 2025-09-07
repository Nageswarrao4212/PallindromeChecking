package com.nageswar.PallindromeChecker;

public class PallindromeChecker {
	public static boolean isPallindrome(String str) {
		str=str.toLowerCase();
		int left =0;
		int right =str.length()-1;
		while(left<right) {
			if(str.charAt(left)!=str.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}
		

	public static void main(String[] args) {
		
		String s1="Madam";
		String s2="Hello";
		System.out.println(s1+ " is a pallindrome"+" "+isPallindrome(s1) );
		System.out.println(s2+ " is a pallindrome "+" "+isPallindrome(s2));

	}

}
