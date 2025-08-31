package com.java.SD.Abstract.Factory.DesignPattern;

public class SpringBootDeveloper implements Employee{

	@Override
	public int salary() {
		return 75000;
	}

	@Override
	public String name() {
		System.out.println("I'm SpringBoot Developer");
		return "SpringBoot Developer";
	}

}
