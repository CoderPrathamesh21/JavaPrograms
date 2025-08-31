package com.java.Arrays;

import java.util.Arrays;

public class RemoveElementFromArray {

	public static void main(String[] args) {
		
		int arr[] = {13, 24, 6, 19, 23, 31};
		
		int element = 6;
		
		int newArr[] = removeElement(arr, element);
		System.out.println(Arrays.toString(newArr));

	}

	private static int[] removeElement(int[] arr, int element) {
		
		int index = 0;
		int newArr[] = new int[arr.length - 1];
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != element) {
				newArr[index++] = arr[i];
			}
		}
		
		return newArr;
	}

}
