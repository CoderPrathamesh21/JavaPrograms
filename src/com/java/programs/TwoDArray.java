package com.java.programs;

public class TwoDArray {
	
	public static void main(String args[]) {
		
		int arr[][] = {
				{2, 4, 6},
				{5, 10},
				{3, 6, 9}
				
		};
		
		for (int row = 0; row < arr.length; row++) {
			
			for (int col = 0; col < arr[row].length; col++) {
				System.out.print(arr[row][col] + " ");
			}
			
			System.out.println();
		}
	}

}
