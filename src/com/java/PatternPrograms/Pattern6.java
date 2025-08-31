package com.java.PatternPrograms;

public class Pattern6 {
	
	public static void main(String args[]) {
		
		pattern6(5);
	}
	
	static void pattern6(int n) {
		
		for (int row = 1; row <= n; row++) {
			
			int space = n- row;
			for (int s = 0; s < space; s++) {
				System.out.print("  ");
			}
			
			for (int col = row; col >= 1; col--) {
				System.out.print(col + " ");
			}
			
			for (int col = 2; col <= row; col++) {
				System.out.print(col + " ");
			}
			
			System.out.println();
		}
	}

}
