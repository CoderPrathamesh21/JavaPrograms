package com.java.Strings;

public class MakeStringAnagrams {

	public static void main(String[] args) {
		
		String s1 = "rate";
		String s2 = "tars";
		
		System.out.println(makingAnagrams(s1, s2));

	}

	private static int makingAnagrams(String s1, String s2) {
		
		int charArr[] = new int[26];
		
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		
		for (int i = 0; i < s1.length(); i++) {
			charArr[s1.charAt(i) - 'a']++;
		}
		
		for (int i = 0; i < s2.length(); i++) {
			charArr[s2.charAt(i) - 'a']--;
		}
		
		int total = 0;
		
		for (int i = 0; i < charArr.length; i++) {
			total = total + Math.abs(charArr[i]);
		}
		
		return total;
		
	}

}
