package com.java.Strings;

import java.util.Arrays;

public class CheckingStringsAnagrams {

	public static void main(String[] args) {
		
		String s1 = "listen";
		String s2 = "silent";
		
		System.out.println(AreAnagrams(s1, s2));
		
	}

	private static boolean AreAnagrams(String s1, String s2) {
		
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		
		char arr1[] = s1.toCharArray();
		char arr2[] = s2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		boolean check = Arrays.equals(arr1, arr2);
		return check;
	}

}
