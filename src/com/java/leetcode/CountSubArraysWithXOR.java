package com.java.leetcode;

import java.util.HashMap;

public class CountSubArraysWithXOR {

	public static void main(String[] args) {
		
		int arr[] = {4, 2, 2, 6, 4};
		
		int k = 6;
		
		System.out.println(countXORs(arr, k));

	}

	private static int countXORs(int[] arr, int k) {
		
		HashMap<Integer, Integer> freq = new HashMap<>();
		
		int count = 0;
		int x = 0;
		int n = arr.length;
		
		for (int i = 0; i<n; i++) {
			x = x ^ arr[i];
			
			if (freq.get(x ^ k) != null) {
				count = count + freq.get(x ^ k);
			}
			
			if (x == k) {
				count++;
			}
			
			if (freq.get(x) != null) {
				freq.put(x, freq.get(x) + 1);
			}
			else {
				freq.put(x, 1);
			}
		}
		
		return count;
	}

}
