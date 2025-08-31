package com.java.Arrays;

public class ConsecutiveSumOfTarget {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1, 2, 3, 5, 2};
		int target = 8;
		
		System.out.println(findConsecutiveSum(arr, target));

	}
	
	private static boolean findConsecutiveSum(int arr[], int target) {
		
		int i=0;
		int j=0;
		int sum = 0;
		
		while (j < arr.length) {
			
			sum = sum + arr[j];
		
			while (sum > target && i <= j) {
				sum = sum - arr[i];
				i++;
			}
			
			if (sum == target) {
				return true;
			}
			
			j++;
		}
		
		return false;
		
	}

}
