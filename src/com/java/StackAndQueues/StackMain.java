package com.java.StackAndQueues;

public class StackMain {

	public static void main(String[] args) throws StackException {
		
		CustomStack stack = new CustomStack(5);
		
		stack.push(23);
		stack.push(53);
		stack.push(87);
		stack.push(31);
		stack.push(44);
		
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.peek());
		System.out.println(stack.pop());

	}

}
