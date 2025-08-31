package com.java.Strings;

public class WordsReverse {

	public static void main(String[] args) {
		
		String str = "Spring is a java's framework";
		
		String arr[] = str.split(" ");
		
		for (int i=arr.length-1; i>=0; i--) {
			System.out.print(arr[i] + " ");
		}

	}

}
