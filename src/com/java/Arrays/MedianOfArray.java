package com.java.Arrays;

public class MedianOfArray {

	public static void main(String[] args) {
		
		int arr[] = {2, 7, 5, 6, 3, 9};
		
		System.out.println(findMedian(arr));

	}

	private static double findMedian(int[] arr) {
		
		int n = arr.length;
		
		if ( n % 2 == 1) {
			return arr[n/2];
		}
		else {
			return (arr[(n/2) - 1] + arr[n/2]) / 2.0;
		}
		
	}

}
