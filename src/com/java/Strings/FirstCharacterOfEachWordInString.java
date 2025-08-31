package com.java.Strings;

public class FirstCharacterOfEachWordInString {

	public static void main(String[] args) {
		
		String str = "Bachelor Of Medicine And Bachelor Of Surgery";
		
		StringBuilder newStr = firstCharOfEachWord(str);
		System.out.println(newStr);

	}
	
	private static StringBuilder firstCharOfEachWord(String str) {
		
		StringBuilder sb = new StringBuilder();
		
		for (int i=0; i<str.length(); i++) {
			
			if (str.charAt(i) != ' ') {
				
				if (i == 0 || str.charAt(i-1) == ' ') {
					sb.append(str.charAt(i));
				}
			}
		}
		return sb;
		
	}

}
