package com.java.Strings;

public class ToggleString {

	public static void main(String[] args) {
		
		String str = "#DevELopeR@!123";
		
		StringBuilder toggledStr = toggleString(str);
		System.out.println(toggledStr);

	}

	private static StringBuilder toggleString(String str) {
		
		StringBuilder sb = new StringBuilder();
		
		for (int i = 0; i<str.length(); i++) {
			
			char ch = str.charAt(i);
			
			if (ch >= 'A' && ch <= 'Z') {
				sb.append(Character.toLowerCase(ch));
			}
			else if (ch >= 'a' && ch <= 'z') {
				sb.append(Character.toUpperCase(ch));
			}
			else {
				sb.append(ch);
			}
		}
		
		return sb;
	}

}
