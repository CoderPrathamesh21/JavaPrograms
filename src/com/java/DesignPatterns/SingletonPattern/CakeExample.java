package com.java.DesignPatterns.SingletonPattern;

public class CakeExample {
	
	public static void main(String args[]) throws CloneNotSupportedException {
		
		//lazy way
		Cake cake1 = Cake.getCake();
		
		System.out.println(cake1.hashCode());
		
		Cake cake2 = Cake.getCake();
		
		System.out.println(cake2.hashCode());
		
		System.out.println(cake1 == cake2);
		
		//eager way
		System.out.println(Jalebi.getJalebi().hashCode());
		System.out.println(Jalebi.getJalebi().hashCode());
		
		//breaking design pattern by object cloning
		Cake cake3 = (Cake) cake1.clone();
		System.out.println(cake3.hashCode());
		
	}

}
