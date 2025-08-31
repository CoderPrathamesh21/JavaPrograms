package com.java.FactoryPattern;

public class JavaDeveloper implements Employee{

	@Override
	public int salary() {
		
		System.out.println("Java Developer's salary");
		return 50000;
	}

}
