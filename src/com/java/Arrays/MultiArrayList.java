package com.java.Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class MultiArrayList {
	
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter no. of rows: ");
		int rows = sc.nextInt();
		
		System.out.println("Enter no. of cols: ");
		int cols = sc.nextInt();
		
		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		
		System.out.println("Enter elements: ");
		
		//initialization
		for (int i = 0; i < rows; i++) {
			list.add(new ArrayList<>());
		}
		
		// add elements
		for (int i = 0; i < rows; i++) {
			
			for (int j = 0; j < cols; j++) {
				list.get(i).add(sc.nextInt());
			}
			
		}
		
		System.out.println(list);
	}

}
