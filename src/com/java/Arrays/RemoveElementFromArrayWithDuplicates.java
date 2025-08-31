package com.java.Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveElementFromArrayWithDuplicates {

	public static void main(String[] args) {
		
		int arr[] = {3, 8, 12, 16, 8, 19, 25, 8};
		
		int element = 8;
		
		int newArr[] = removeElementFromArrayWithDuplicates(arr, element);
		
		System.out.println(Arrays.toString(newArr));

	}

	private static int[] removeElementFromArrayWithDuplicates(int[] arr, int element) {
		
		ArrayList<Integer> tempList = new ArrayList<>();
		
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != element) {
				tempList.add(arr[i]);
			}
		}
		
//		for (int num : arr) {
//			if (num != element) {
//				tempList.add(num);
//			}
//		}
		
		//convert ArrayList to Array
		
		int result[] = new int[tempList.size()];
		
		for (int i=0; i < tempList.size(); i++) {
			result[i] = tempList.get(i);
		}
		
		return result;
	}

}
