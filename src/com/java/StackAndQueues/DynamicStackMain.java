package com.java.StackAndQueues;

public class DynamicStackMain {

	public static void main(String[] args) throws StackException {
		// TODO Auto-generated method stub
		
		DynamicStack ds = new DynamicStack(5);
		
		ds.push(15);
		ds.push(42);
		ds.push(67);
		ds.push(11);
		ds.push(29);
		ds.push(36);
		ds.push(52);
		
		System.out.println(ds.pop());
		System.out.println(ds.pop());
		System.out.println(ds.pop());
		System.out.println(ds.pop());
		System.out.println(ds.pop());
		System.out.println(ds.pop());
		System.out.println(ds.pop());

	}

}
