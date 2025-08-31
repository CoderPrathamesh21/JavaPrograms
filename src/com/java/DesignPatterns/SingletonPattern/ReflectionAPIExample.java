package com.java.DesignPatterns.SingletonPattern;

import java.lang.reflect.Constructor;

public class ReflectionAPIExample {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		//enum execution
		Samosa samosa =Samosa.INSTANCE;
		System.out.println(samosa.hashCode());
		samosa.test();
		
		Cake cake1 = Cake.getCake();
		System.out.println(cake1.hashCode());
		
		//Reflection API to break singleton constructor
		Constructor<Cake> constructor = Cake.class.getDeclaredConstructor();
		constructor.setAccessible(true);
		Cake cake2 = constructor.newInstance();
		System.out.println(cake2.hashCode());
		
		
		
	}

}
