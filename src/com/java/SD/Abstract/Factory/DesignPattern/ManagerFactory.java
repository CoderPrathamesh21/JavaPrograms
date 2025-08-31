package com.java.SD.Abstract.Factory.DesignPattern;

public class ManagerFactory extends EmployeeAbstractFactory {

	@Override
	public Employee createEmployee() {
		// TODO Auto-generated method stub
		return new Manager();
	}

}
