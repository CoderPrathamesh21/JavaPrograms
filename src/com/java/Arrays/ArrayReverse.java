package com.java.Arrays;

import java.util.Arrays;

public class ArrayReverse {

	public static void main(String[] args) {
		
		int arr[] = {2, 4, 6, 3, 5, 7};
		int start = 0;
		int end = arr.length - 1;
		
		System.out.println(Arrays.toString(reverse(arr, start, end)));

	}

	private static int[] reverse(int arr[], int start, int end) {
		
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
