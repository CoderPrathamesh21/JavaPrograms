package com.java.Recursion;

public class BSWithRecursion {
	
	public static void main(String args[]) {
		
		int arr[] = {6, 15, 24, 33, 42, 51};
		int target = 42;
		
		System.out.println(binarySearch(arr, target, 0, arr.length - 1));
	}
	
	static int binarySearch(int arr[], int target, int s, int e) {
		
		if (s > e) {
			return -1;
		}
		
		int mid = s + (e - s) / 2;
		
		if (arr[mid] == target) {
			return mid;
		}
		
		if (target < arr[mid]) {
			binarySearch(arr, target, s, mid - 1);
		}
		
		return binarySearch(arr, target, mid + 1, e);
		
	}

}
