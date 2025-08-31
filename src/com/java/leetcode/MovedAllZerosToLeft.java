package com.java.leetcode;

import java.util.Arrays;

public class MovedAllZerosToLeft {

	public static void main(String[] args) {
		
		int arr[] = {4, 2, 0, 1, 0};
		
		System.out.println(Arrays.toString(movedAllZerosToLeft(arr)));
	}
	
	private static int[] movedAllZerosToLeft(int[] arr) {
		
		int len = arr.length;
		int index = len - 1;
		
		for (int i=len - 1; i>=0; i--) {
			
			if (arr[i] != 0) {
				arr[index--] = arr[i];
			}
		}
		
		while (index >= 0) {
			arr[index--] = 0;
		}
		
		return arr;
		
	}

}
