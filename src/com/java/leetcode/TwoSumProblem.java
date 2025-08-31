package com.java.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {

	public static void main(String[] args) {
		
		int nums[] = {4, 7, 9, 13, 15};
		int target = 16;
		
		System.out.println(Arrays.toString(twoSum(nums, target)));

	}
	//TC O(N)
	//SC O(N)
	private static int[] twoSum(int[] nums, int target) {
		
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		int result[] = new int[2];
		
		for (int i = 0; i < nums.length; i++) {
			if (map.containsKey(target - nums[i])) {
				result[1] = i;
				result[0] = map.get(target - nums[i]);
				return result;
			}
			else {
				map.put(nums[i], i);
			}
		}
		
		return result;
	}

}
