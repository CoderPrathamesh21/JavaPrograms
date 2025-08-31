package com.java.Strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountNumberOfWordssAndCharactersOfWords {

	public static void main(String[] args) {
		
		String str = "Java Developer";
		
		String words[] = str.trim().split("\\s+");

		
		for (String word : words) {
			System.out.println(word + ":" + word.length());
		}
		
//		Map<Character, Long> countMap = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//		System.out.println(countMap);
		
//		Using streams
		Map<String, Integer> charCount = Arrays.stream(str.split("\\s+"))
				.collect(Collectors.toMap(w -> w, w -> w.length()));
		System.out.println(charCount);

	}

}
