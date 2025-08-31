package com.java.Arrays;

public class MaxInRange {
	
	public static void main(String args[]) {
		
		int arr[] = {4, 12, 26, 17, 9, 14};
		
		System.out.println(max(arr, 1, 4));
	}
	
	static int max(int arr[], int first, int second) {
		
		int max = arr[0];
		
		for (int i = first; i <= second; i++) {
			
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}
	

}
