package com.java.Abstract.Factory.DesignPattern;

public class EmployeeFactory {
	
	public static Employee getEmployee(EmployeeAbstractFactory factory) {
		return factory.createEmployee();
	}

}
