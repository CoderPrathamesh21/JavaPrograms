package com.java.leetcode;

public class MaximumSubArray {

	public static void main(String[] args) {
		
		int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		
		int maxSubArray = findMaxSubArray(arr);
		System.out.println(maxSubArray);

	}
	//TC:O(n), SC:O(1)
	private static int findMaxSubArray(int arr[]) {
		
		int maxSum =Integer.MIN_VALUE;
		int currentSum = 0;
		
		for (int i=0; i<arr.length; i++) {
			
			if (currentSum >= 0) {
				currentSum += arr[i];
			}
			else {
				currentSum = arr[i];
			}
			maxSum = Math.max(maxSum, currentSum);
		}
	
		return maxSum;
		
	}

}
