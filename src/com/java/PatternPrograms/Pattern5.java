package com.java.PatternPrograms;

public class Pattern5 {
	
	public static void main(String args[]) {
		
		pattern4(5);
	}
	
	static void pattern4(int n) {
		
		for (int row = 0; row < 2 * n; row++) {
			
			int totalColsInRow = row > n ? 2 * n - row : row;
			
			int space = n - totalColsInRow;
			
			for (int s = 0; s < space; s++) {
				System.out.print(" ");
			}
			
			for (int col = 0; col < totalColsInRow; col++) {
				
				System.out.print("*" + " ");
			}
			System.out.println();
		}
		
	}

}
