package com.java.Strings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatativeCharacter {

	public static void main(String[] args) {
		
		String str = "aabbddef";
		
		//Second non-repeatative character using stream
		char secondNonRepeatativeCharacter = str.chars().mapToObj(ch -> (char) ch)
											.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
											.entrySet().stream()
											.filter(entry -> entry.getValue() == 1)
											.map(Map.Entry::getKey)
											.skip(1)
											.findFirst().orElse(null);
		
		System.out.println(secondNonRepeatativeCharacter);
		
		System.out.println("==========");
		
		System.out.println(getFirstNonRepeatativeCharacter(str));

	}
	
	private static  char getFirstNonRepeatativeCharacter(String str) {
		
		Map<Character, Integer> countMap = new LinkedHashMap<>();
		
//		for (char ch : str.toCharArray()) {
//			countMap.put(ch, countMap.containsKey(ch) ? countMap.get(ch) + 1 : 1);
//		}
//		
//		for (Entry<Character, Integer> entry : countMap.entrySet()) {
//			if (entry.getValue() == 1) {
//				return entry.getKey();
//			}
//		}
//		
//		return 0;
//		
		for (int i = 0; i < str.length(); i++) {
			if (countMap.containsKey(str.charAt(i))) {
				countMap.put(str.charAt(i), countMap.get(str.charAt(i)) + 1);
			}
			else 
			{
				countMap.put(str.charAt(i), 1);
			}
		}
		 
		for (Entry<Character, Integer> entry : countMap.entrySet()) {
			if (entry.getValue() == 1) {
				return entry.getKey();			
				}
		}
		
		//to find 2nd non-repeatative character
//		int count = 0;
//		for (Entry<Character, Integer> entry : countMap.entrySet()) {
//			if (entry.getValue() == 1) {
//				count++;
//				if (count == 2) {
//					return entry.getKey();			
//				}
//			}	
//		}
		
		
		return 0;
	}
	

}
