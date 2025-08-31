package com.java.Arrays;

import java.util.stream.IntStream;

public class AlternateElements {

	public static void main(String[] args) {
		
		int arr[] = {4, 7, 11, 14, 21, 28, 31};
		
		for (int i=0; i<arr.length; i += 2) {
			System.out.print(arr[i] + ",");
		}
		
		System.out.println();
		
		//Using stream
		
		IntStream.range(0, arr.length)
		.filter(i -> i % 2 == 0) // filtering only even indexes
		.map(i -> arr[i]) //maps each index to it array value
		.forEach(System.out::println);
	

	}

}
