package com.java.leetcode;

import java.util.HashMap;

public class LengthOfLongestSubString {

	public static void main(String[] args) {
		
		String s = "abcaabcdbca";
		
		System.out.println(lengthOfLongestSubString(s));
	}

	private static int lengthOfLongestSubString(String s) {
		
		HashMap<Character, Integer> map = new HashMap<>();		
		int left = 0;
		int right = 0;
		int n = s.length();
		int lenOfSubStr = 0;
		
		while (right < n) {
			
			if (map.containsKey(s.charAt(right))) {
				left = Math.max(map.get(s.charAt(right)) + 1, left);
			}
			
			map.put(s.charAt(right), right);
			lenOfSubStr = Math.max(lenOfSubStr, right - left + 1);
			right++;
			
		}
		
		return lenOfSubStr;
	}
	
	

}
