package com.java.SD.Abstract.Factory.DesignPattern;

public class AndroidDevFactory extends EmployeeAbstractFactory{

	@Override
	public Employee createEmployee() {
		
		return new AndroidDeveloper();
	}

}
