package com.java.PatternPrograms;

public class Pattern8 {
	
	public static void main(String args[]) {
		pattern8(4);
	}
	
	static void pattern8(int n) {
		n = 2 * n;
		
		for (int row = 0; row <= n; row++) {
			
			for (int col = 0; col <= n; col++) {
				int atEveryIndex = Math.min(Math.min(row, col), Math.min(n-col, n-row));
				
				System.out.print(atEveryIndex + " ");
			}
			
			System.out.println();
		}
	}

}
