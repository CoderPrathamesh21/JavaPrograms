package com.java.SD.Abstract.Factory.DesignPattern;

public class AndroidDeveloper implements Employee{

	@Override
	public int salary() {
		
		return 65000;
	}

	@Override
	public String name() {
		
		System.out.println("I'm Android Developer.");
		return "Android Developer";
	}

}
