package com.java.Arrays;

import java.util.Arrays;

public class ReverseArray {

	public static void main(String[] args) {
		
		int arr[] = {3, 9, 11, 121, 16, 256};
		System.out.println("Original Array: " + Arrays.toString(arr));
		reverse(arr);
		System.out.println("Reverse Array:- " + Arrays.toString(arr));
		
	}
	
	static void reverse(int arr[]) {
		
		int start = 0;
		int end = arr.length - 1;
		
		while (start < end) {
			swap(arr, start, end);
			start++;
			end--;
		}
		
	}
	
	static void swap(int arr[], int index1, int index2) {
		
		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;
	}

}
