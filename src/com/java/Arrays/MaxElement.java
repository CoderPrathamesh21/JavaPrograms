package com.java.Arrays;

import java.util.Arrays;

public class MaxElement {
	
	public static void main(String args[]) {
		
		int arr[] = {5, 8, 23, 16, 20, 12};
		
		System.out.println(max(arr));
	}
	
	//TC: O(n), SC: O(1)
	
	static int max(int arr[]) {
		
		int max = arr[0];
		
		for (int i = 1; i < arr.length; i++) {
			
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		
		return max;
	}
	

}
