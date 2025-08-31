package com.java.Strings;

public class RemoveSpecialChars {

	public static void main(String[] args) {
		
		String str = "#@Java@#";
		
		StringBuilder newStr = removeSpecialCharacters(str);
		System.out.println(newStr);

	}
	
	private static StringBuilder removeSpecialCharacters(String str) {
		
		StringBuilder sb = new StringBuilder();
		
		for (int i=0; i<str.length(); i++) {
			char ch = str.charAt(i);
			
			if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
				sb.append(ch);
			}
		}
		
		return sb;
		
	}

}
