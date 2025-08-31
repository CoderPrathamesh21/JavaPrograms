package com.java.FactoryPattern;

public class DevelopersClient {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp = EmployeeFactory.getEmployeeSalary("Android Developer");
		int sal = emp.salary();
		System.out.println(sal);
		
		Employee emp1 = EmployeeFactory.getEmployeeSalary("Java Developer");
		int sal1 = emp1.salary();
		System.out.println(sal1);


	}

}
