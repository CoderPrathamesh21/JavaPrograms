package com.java.Strings;

public class NumberOfWordsInString {

	public static void main(String[] args) {
		
		String str = "Java and Springboot Developer.";
		
		System.out.println(countNumberOfWords(str));
	}

	private static int countNumberOfWords(String str) {
		
		int count = 0;
		
		if (str.charAt(0) != ' ') {
			count++;
		}
		
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == ' ') {
				count++;
			}
		}
		
		return count;
	}

}
