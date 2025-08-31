package com.java.Arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

	public static void main(String[] args) {
		
		int nums[] = {3, 2, 4, 1, 15, 13, 14, 16, 12};
		
		System.out.println(longestSequence(nums));

	}

	private static int longestSequence(int[] nums) {
		
		Set<Integer> hashset = new HashSet<>();
		
		for (int num : nums) {
			hashset.add(num);
		}
		
		int longestStreak = 0;
		
		for (int num : nums) {
			
			if (!hashset.contains(num-1)) {
				int currentNum = num;
				int currentStreak = 1;
				
				while (hashset.contains(currentNum+1)) {
					currentNum++;
					currentStreak++;
				}
				
				longestStreak = Math.max(longestStreak, currentStreak);
			}
			
		}
		
		
		return longestStreak;
	}

}
