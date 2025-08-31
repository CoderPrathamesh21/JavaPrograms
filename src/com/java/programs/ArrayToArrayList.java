package com.java.programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayToArrayList {

	public static void main(String[] args) {
		
		String colors[] = {"pink", "red", "blue"};
		
		//mthd1
		List list = Arrays.asList(colors);
		System.out.println(list);
		
		//mthd2
		List<String> list1 = new ArrayList<>();
		//Collections.addAll(list1, colors);
		//System.out.println(list1);
		
		//mthd3
		for (String strings : colors) {
			list1.add(strings);
		}
		System.out.println(list1);
	}

}
