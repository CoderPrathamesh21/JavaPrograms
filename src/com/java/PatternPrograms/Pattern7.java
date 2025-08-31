package com.java.PatternPrograms;

public class Pattern7 {
	
		public static void main(String args[]) {
					
			pattern7(5);
		}
		
		static void pattern7(int n) {
			
			for (int row = 1; row <= 2*n; row++) {
				
				int totalColsInRow = row > n ? 2 * n - row : row;
				
				int space = n- totalColsInRow ;
				for (int s = 0; s < space; s++) {
					System.out.print("  ");
				}
				
				for (int col = totalColsInRow; col >= 1; col--) {
					System.out.print(col + " ");
				}
				
				for (int col = 2; col <= totalColsInRow; col++) {
					System.out.print(col + " ");
				}
				
				System.out.println();
			}
		}

}
