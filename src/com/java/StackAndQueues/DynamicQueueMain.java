package com.java.StackAndQueues;

public class DynamicQueueMain {

	public static void main(String[] args) throws Exception {
		
		DynamicQueue queue = new DynamicQueue(5);
		
		queue.insert(16);
		queue.insert(32);
		queue.insert(48);
		queue.insert(24);
		queue.insert(40);
		queue.insert(72);
		
		queue.display();
		
		System.out.println(queue.remove());
		queue.insert(8);
		queue.display();

	}

}
