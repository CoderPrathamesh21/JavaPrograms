package com.java.leetcode;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class FourSum {

	public static void main(String[] args) {
		
		int nums[] = {2,3,1,4,4,1,3,1,2,4};
		int target = 9;
		
		System.out.println(fourSum(nums, target));
	}

	private static ArrayList<List<Integer>> fourSum(int[] nums, int target) {
		
		ArrayList<List<Integer>> res = new ArrayList<List<Integer>>();
		
		if (nums == null || nums.length == 0) {
			return res;
		}
		
		int n = nums.length;
		
		Arrays.sort(nums); // 1,1,1,2,2,3,3,4,4,4
		
		for (int i = 0; i < n; i++) {
			
			for (int j = i+1; j < n; j++) {
				
				int target2 = target - nums[j] - nums[i];
				
				int front  = j + 1;
				int back = n - 1;
				
				while (front < back) {
					
					int twoSum = nums[front] + nums[back];
					
					if (twoSum < target2) {
						front++;
					}
					else if (twoSum > target2) {
						back--;
					}
					else {
						List<Integer> quad = new ArrayList<>();
						
						quad.add(nums[i]);
						quad.add(nums[j]);
						quad.add(nums[front]);
						quad.add(nums[back]);
						
						res.add(quad);
						
						//processing the duplicates of number 3
						while (front < back && nums[front] == quad.get(2)) {
							++front;
						}
						
						//processing the duplicates of number 4
						while (front < back && nums[back] == quad.get(3)) {
							--back;
						}
					}
				}
				
				while (j+1 < n && nums[j+1] == nums[j]) ++j;
			}
			
			while (i+1 < n && nums[i+1] == nums[i]) ++i;
		}
		
		return res;
	}

}
