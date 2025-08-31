package com.java.StackAndQueues;

public class QueueMain {

	public static void main(String[] args) throws Exception {
		
		CustomQueue queue = new CustomQueue(5);
		
		queue.insert(16);
		queue.insert(32);
		queue.insert(48);
		queue.insert(24);
		queue.insert(40);
		
		queue.display();
		
		System.out.println(queue.remove());
		
		queue.display();
		
	}

}
