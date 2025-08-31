package com.java.Arrays;

public class MaxConsecutiveOnes {

	public static void main(String[] args) {
		
		int arr[] = {1,1,1,0,0,0,1,1,1,1,0};
		int k = 2;
		
		System.out.println(longestOnes(arr, k));
	}
	
	private static int longestOnes(int arr[], int k) {
		
		int left = 0; 
		int right = 0;
		int maxLen = 0;
		int zeroCount = 0;
		
		while (right < arr.length) {
			
			if (arr[right] == 0) {
				zeroCount++;
			}
			
			while (zeroCount > k) {
				
				if (arr[left] == 0) {
					zeroCount--;
				}
				left++;
			}
			
			maxLen = Math.max(maxLen, right - left + 1);
			right++;
		}
		
		return maxLen;
	}

}
