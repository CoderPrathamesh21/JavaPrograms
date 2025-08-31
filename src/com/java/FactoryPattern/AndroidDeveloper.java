package com.java.FactoryPattern;

public class AndroidDeveloper implements Employee{

	@Override
	public int salary() {
		
		System.out.println("Android Developer's salary");
		return 65000;
	}

}
