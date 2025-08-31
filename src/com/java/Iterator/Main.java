package com.java.Iterator;

public class Main {

	public static void main(String[] args) {
		
		UserManagement userManagement = new UserManagement();
		
		userManagement.addUser(new User("Rutu", "31"));
		userManagement.addUser(new User("Convey", "45"));
		userManagement.addUser(new User("Rachin", "17"));
		userManagement.addUser(new User("Jaddu", "8"));
		
		MyIterator myIterator = userManagement.getIterator();
		
		while (myIterator.hasNext()) {
			User user = (User) myIterator.next();
			System.out.println(user.getName());
		}
		

	}

}
