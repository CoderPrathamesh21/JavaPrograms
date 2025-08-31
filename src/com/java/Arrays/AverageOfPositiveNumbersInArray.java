package com.java.Arrays;

public class AverageOfPositiveNumbersInArray {

	public static void main(String[] args) {
		
		int arr[] = {-3, -2, 0, -7, 25, 12, -11};
		
		System.out.println(averageOfPositiveNumbers(arr));
	}

	private static double averageOfPositiveNumbers(int[] arr) {
		
		int sum = 0;
		int count = 0;
		
		for (int i=0; i<arr.length; i++) {
			if (arr[i] > 0) {
				sum += arr[i];
				count++;
			}
		}
		
		if (count > 0) {
			double avg = (double) sum/count;
			return avg;
		}
		
		return 0;
		
	}

}
