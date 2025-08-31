package com.java.Strings;

import java.util.HashMap;
import java.util.Map;

public class GoodBadString {

	public static void main(String[] args) {
		
		String str = "abcbca";
		
		System.out.println(IsGoodString(str));
	}
	
	private static boolean IsGoodString(String str) {
		
		Map<Character, Integer> map = new HashMap<>();
		
		for (char ch : str.toCharArray()) {
			
			if (Character.isWhitespace(ch)) {
				continue;
			}
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		
		int freq = -1;
		
		for (int count : map.values()) {
			
			if (freq == -1) {
				freq = count;
			}
			else if (count != freq) {
				return false;
			}
		}
		
		return true;
		
	}

}
