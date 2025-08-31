package com.java.Strings;

public class LengthOfLastWord {

	public static void main(String[] args) {
		
		String str = "Chennai Super Kings";
		
		System.out.println(countLengthLastWord(str));
	}
	
	private static int countLengthLastWord(String str) {
		
		int length = 0;
		int i = str.length()-1;
		
		while (i >= 0 && str.charAt(i) == ' ') {
			i--;
		}
		
		while (i >= 0 && str.charAt(i) != ' ') {
			length++;
			i--;
		}
		
		return length;
		
	}

}
