package com.java.DesignPatterns.SingletonPattern;

public class Jalebi {
	
	//eager way
	private static Jalebi jalebi = new Jalebi();
	
	public static Jalebi getJalebi() {
		
		return jalebi;
	}

}
