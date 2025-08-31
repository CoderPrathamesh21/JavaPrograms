package com.java.Arrays;

import java.util.Arrays;

public class RotateArrayToLeft {

	public static void main(String[] args) {
		
		int arr[] = {1, 2, 3, 4, 5, 6, 7};
		int k = 2;
		
		k %= arr.length;
		
		int start = 0;
		int end = arr.length - 1;
		
		reverse(arr, start, end);
		reverse(arr, start, end-k);
		reverse(arr, end-k+1, end);
		
		System.out.println(Arrays.toString(arr));

	}

		private static int[] reverse(int[] arr, int start, int end) {
		
		while (start < end) {
			
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--;
		}
		
		return arr;
		
	}	
}
