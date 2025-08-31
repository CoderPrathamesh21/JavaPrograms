package com.java.FactoryPattern;

public class EmployeeFactory {
	
	public static Employee getEmployeeSalary(String empType) {
		
		if (empType.trim().equalsIgnoreCase("Android Developer")) {
			return new AndroidDeveloper();
		}
		else if (empType.trim().equalsIgnoreCase("Java Developer")) {
			return new JavaDeveloper();
		}
		else {
			return null;
		}
	}

}
