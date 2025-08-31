package com.java.Builder;

public class User {
	
	private final String username;
	private final String emailId;
	
	private User(UserBuilder builder) {
		//initialize
		this.username = builder.username;
		this.emailId = builder.emailId;
	}
	
	public String username() {
		return username;
	}
	
	public String emailId() {
		return emailId;
	}
	
	@Override
	public String toString() {
		return "User [username=" + username + ", emailId=" + emailId + "]";
	}

	//declaring inner class to create objects
	static class UserBuilder  {
		
		private  String username;
		private  String emailId;
		
		public UserBuilder() {
			
		}
		
		//Another way to create object
		public static UserBuilder builder() {
			return new UserBuilder();
		}
		
		public UserBuilder setUsername(String username) {
			this.username = username;
			return this;
		}
		
		public UserBuilder setemailId(String emailId) {
			this.emailId = emailId;
			return this;
		}
		
		public User build() {
			User user = new User(this);
			return user;
		}
		
	}
	
}	
	

