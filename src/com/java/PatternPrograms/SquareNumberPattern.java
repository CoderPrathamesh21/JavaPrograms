package com.java.PatternPrograms;

public class SquareNumberPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 4;
		int s = 1;
		
		for (int i=1; i<n; i++) {
			
			for (int j=1; j<=i; j++) {
				
				System.out.println(" ");
				
					for (int k=1; k < 2*i-1; k++) {
						System.out.print(s*s + " ");
						s++;
					}
			}
			
			System.out.println();
		}

	}

}
