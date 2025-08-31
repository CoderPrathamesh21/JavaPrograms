package com.java.Arrays;

import java.util.Arrays;

public class MeansAndMedian {

	public static void main(String[] args) {
		
		int arr[] = {1, 5, 8, 11, 16, 19};
		
		System.out.println(Arrays.toString(calculateMeanMedian(arr)));

	}
	
	private static double[] calculateMeanMedian(int arr[]) {
		
		int sum = 0;
		double result[] = new double[2];
		
		for (int i=0; i<arr.length; i++) {
			 
			sum = sum + arr[i];
		}
		
		double mean = (double) sum/arr.length;
		double median = 0.0;
		
		if (arr.length % 2 == 0) {
			median = (arr[arr.length/2-1] + arr[arr.length/2]) / 2.0;
		}
		else {
			median = arr[arr.length/2] / 2.0;
		}
		
		result[0] = mean;
		result[1] = median;
		
		return result;
		
		
	}
 
}
