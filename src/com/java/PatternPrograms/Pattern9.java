package com.java.PatternPrograms;

public class Pattern9 {
	
	public static void main(String args[]) {
		pattern9(4);
	}
	
	static void pattern9(int n) {
		int originalN = n;
		n = 2 * n -1;
		
		for (int row = 0; row <= n; row++) {
			
			for (int col = 0; col <= n; col++) {
				int atEveryIndex = originalN - Math.min(Math.min(row, col), Math.min(n-col, n-row));
				
				System.out.print(atEveryIndex + " ");
			}
			
			System.out.println();
		}
	}

}
