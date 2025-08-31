package com.java.SD.Abstract.Factory.DesignPattern;

public class Client {

	public static void main(String[] args) {
		
		Employee e1 = EmployeeFactory.getEmployee(new AndroidDevFactory());
		e1.name();
		int sal = e1.salary(); System.out.println(sal);
		
		Employee e2 = EmployeeFactory.getEmployee(new SpringBootDevFactory());
		e2.name();
		int sal2 = e2.salary(); System.out.println(sal2);
		
		Employee m1 = EmployeeFactory.getEmployee(new ManagerFactory());
		m1.name();
		int sal3 = m1.salary(); System.out.println(sal3);
	}

}
