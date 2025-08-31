package com.java.Strings;


import java.util.LinkedHashMap;
import java.util.Map;

public class LongestSubString {

	public static void main(String[] args) {
		
		String str = "abcbabcd";
		
		System.out.println(longestSubString(str));

	}
	
	private static String longestSubString(String str) {
		
		Map<Character, Integer> map = new LinkedHashMap<>();
		
		int left =0;
		int right = 0;
		int longestLen = 0;
		int n = str.length();
		int startIndex = 0;
		
		while (right < n ) {
			
			char ch = str.charAt(right);
			
			if (map.containsKey(ch)) {
				left = Math.max(map.get(ch) + 1, left);
			}
			
			map.put(ch, right);
			
			if (right - left + 1 > longestLen) {
				longestLen = right - left + 1;
				startIndex = left;
			}
			right++;
			
		}
				
		return str.substring(startIndex, startIndex+longestLen);
		
		
	}

}
