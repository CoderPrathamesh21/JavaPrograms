package com.java.programs;

import java.util.Random;

public class RandomNumber {

	public static void main(String[] args) {
		
		Random random = new Random();
		
		int randomNumber = random.nextInt(101);
		
		System.out.println(randomNumber);

	}

}
