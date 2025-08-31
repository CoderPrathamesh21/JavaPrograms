package com.java.leetcode;

public class HappyNumberSecondApproach {

	public static void main(String[] args) {
		
		int n = 19;
		
		System.out.println(isHappyNumber(n));

	}
	
	private static boolean isHappyNumber(int n) {
		
		int slow = n;
		int fast =n;
		
		do {
			slow = calcSquare(slow);
			fast = calcSquare(calcSquare(fast));
		} while (slow != fast);
		
		if (slow == 1) {
			return true;
		}
		else {
			return false;
		}
	}
	
	static int calcSquare(int num) {
		
		int sum = 0;
		
		while (num != 0) {
			
			int rem = num % 10;
			sum = sum +rem * rem;
			num = num / 10;
		}
		
		return sum;
	}

}
