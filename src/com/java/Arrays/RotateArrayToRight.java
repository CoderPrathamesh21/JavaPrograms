package com.java.Arrays;

import java.util.Arrays;

public class RotateArrayToRight {

	public static void main(String[] args) {
		
		int arr[] = {1, 2, 3, 4, 5, 6, 7};
		int k = 2;
		k = k % arr.length;
		int start = 0;
		int end = arr.length - 1;
		
		reverse(arr, start, end);
		reverse(arr, start, k-1);
		reverse(arr, k, end);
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
