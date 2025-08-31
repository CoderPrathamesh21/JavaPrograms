package com.java.Strings;

public class ReverseStringUsingRecursion {

	public static void main(String[] args) {
		
		String str = "Palindrome";
		
		String reverseString = reverse(str);

		System.out.println(reverseString);
	}

	private static String reverse(String str) {
		
		//base condition
		if (str == null || str.length() <= 1) {
			return str;
		}
		
		return str.charAt(str.length() - 1) + reverse(str.substring(0, str.length() - 1));
	}

}
