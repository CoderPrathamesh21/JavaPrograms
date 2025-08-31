package com.java.Builder;

import com.java.Builder.User.UserBuilder;

public class MainUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		User user = new User.UserBuilder()
				.setUsername("alex123")
				.setemailId("alex@gmail.com")
				.build();
		
		System.out.println(user);
		
		User user2 = UserBuilder.builder()
				.setUsername("bob12")
				.setemailId("bob@gmail.com")
				.build();
		System.out.println(user2);

	}

}
