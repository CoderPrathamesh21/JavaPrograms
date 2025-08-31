package com.java.Arrays;

import java.util.Arrays;

public class MergeTwoSortedArray {

	public static void main(String[] args) {
		
		int arr1[] = {1, 3, 5, 7};
		int arr2[] = {0, 2, 6, 8, 9};
		
		int mergedArray[] = mergedSortedArrays(arr1, arr2);
		
		System.out.print(Arrays.toString(mergedArray));
	}

	private static int[] mergedSortedArrays(int[] arr1, int[] arr2) {
		
		int i = 0,j = 0,k = 0;
		
		//creating new array to store the merged result
		int mergedArray[] = new int[arr1.length + arr2.length];
		
		//merge elements from both arrays in sorted array
		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] < arr2[j]) {
				mergedArray[k++] = arr1[i++];
			}
			else {
				mergedArray[k++] = arr2[j++];
			}
		}
		
		while (i < arr1.length) {
			mergedArray[k++] = arr1[i++];
		}
		
		while (j < arr2.length) {
			mergedArray[k++] = arr2[j++];
		}
		
		return mergedArray;
	}


}
