package com.java.Arrays;

import java.util.HashMap;
import java.util.Map;

public class LargestSubArrayWithZeroSum {

	public static void main(String[] args) {
		
		int arr[] = {1, -1, 3, 2, -2, -8, 1, 7, 10, 13};
		
		int n = arr.length;
		
		System.out.println(maxLength(arr, n));
	}
	
	// TC: O(n), SC: O(n)

	private static int maxLength(int[] arr, int n) {
		
		Map<Integer, Integer> map = new HashMap<>();
		
		int maxLen = 0;
		int sum = 0;
		
		for (int i = 0; i < n; i++) {
			sum = sum + arr[i];
			
			if (sum == 0) {
				maxLen = i + 1;
			}
			else 
			{
				if (map.get(sum) != null) {
					maxLen = Math.max(maxLen, i - map.get(sum));
				}
				else {
					map.put(sum, i);
				}
			}
		}
		
		return maxLen;
	}

}
