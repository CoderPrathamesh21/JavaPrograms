package com.java.SD.Abstract.Factory.DesignPattern;

public class SpringBootDevFactory extends EmployeeAbstractFactory{

	@Override
	public Employee createEmployee() {
		
		return new SpringBootDeveloper();
	}

}
