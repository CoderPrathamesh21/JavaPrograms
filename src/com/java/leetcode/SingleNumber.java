package com.java.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SingleNumber {

	public static void main(String[] args) {
		
		int arr[] = {4,1,2,1,3,4,2};
		
		System.out.println(findSingleNumber(arr));

	}
	
	private static int findSingleNumber(int arr[]) {
		
		//for this code TC=O(N), SC=O(1)
//		Map<Integer, Integer> map = new HashMap<>();
//		
//		for (int num : arr) {
//			map.put(num, map.getOrDefault(num, 0) + 1);
//		}
//		
//		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
//			
//			if (entry.getValue() == 1) {
//				return entry.getKey();
//			}
//		}
//		
//		return -1;
		
		// In below code sc= O(1)
		//Use this approach when you guaranteed that single number appears only once
		int res = 0;
		
		for (int num : arr) {
			res = res ^ num;
		}
		
		return res;
	}

}
