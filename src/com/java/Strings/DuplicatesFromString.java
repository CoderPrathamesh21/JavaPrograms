package com.java.Strings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class DuplicatesFromString {

	public static void main(String[] args) {
		
		System.out.println(findDuplicatesFromString("missicippi"));
	}
	
	private static Set<Character> findDuplicatesFromString(String str) {
		
		Set<Character> duplicates = new LinkedHashSet<>();
		
		HashMap<Character, Integer> countMap = new HashMap<>();
		
//		for (int i = 0; i < str.length(); i++) {
//			
//			if(countMap.containsKey(str.charAt(i))) {
//				countMap.put(str.charAt(i), countMap.get(str.charAt(i)) + 1);
//			}
//			else {
//				countMap.put(str.charAt(i), 1);
//			}
//		}
//		for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
//			if (entry.getValue() > 1) {
//				duplicates.add(entry.getKey());
//			}
//		}
		
		for (char ch : str.toCharArray()) {
			countMap.put(ch, countMap.containsKey(ch) ? countMap.get(ch) + 1 : 1);
		}
		
		for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
			if (entry.getValue() > 1) {
				duplicates.add(entry.getKey());
			}
		}
		
		return duplicates;
		
	}

}
