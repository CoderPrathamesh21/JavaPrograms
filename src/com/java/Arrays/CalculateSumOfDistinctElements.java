package com.java.Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CalculateSumOfDistinctElements {

	public static void main(String[] args) {
		
		int arr[] = {15, 17, 15, 19, 21, 19, 24};
		System.out.println(sumOfDistinctNumbers(arr));
	}
	
	private static int sumOfDistinctNumbers(int arr[]) {
		
		Map<Integer, Integer> map = new HashMap<>();
		int sum = 0;
		
		for (int i=0; i<arr.length; i++) {
			
			if (map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i]) + 1);
			}
			else {
				map.put(arr[i], 1);
			}
		}
		
		for (int num : map.keySet()) {
			if (map.get(num) == 1) {
				sum = sum + num;
			}
		}
		
		return sum;
	}

}
