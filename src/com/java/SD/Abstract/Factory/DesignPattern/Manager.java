package com.java.SD.Abstract.Factory.DesignPattern;

public class Manager implements Employee{

	@Override
	public int salary() {
		// TODO Auto-generated method stub
		return 100000;
	}

	@Override
	public String name() {
		// TODO Auto-generated method stub
		System.out.println("I'm Manager");
		return "Manager";
	}

}
