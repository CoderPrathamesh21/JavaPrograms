package com.java.leetcode;

import java.util.HashSet;

public class HappyNumber {
	
	public static void main(String args[]) {
		
		int n = 19;
		
		System.out.println(isHappyNumber(n));
	}
	
	private static boolean isHappyNumber(int n) {
		
		HashSet<Integer> set = new HashSet<>();
		
		while (n != 1) {
			
			if (set.contains(n)) {
				return false;
			}
			set.add(n);
			n = calSquare(n);
		}
		
		return true;
	}
	
	static int calSquare(int num) {
		
		int sum = 0;
		
		while (num != 0) {
			
			int rem = num % 10;
			sum = sum + rem*rem;
			num = num / 10;
		}
		
		return sum;
	}

}
