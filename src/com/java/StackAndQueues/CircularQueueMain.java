package com.java.StackAndQueues;

public class CircularQueueMain {

	public static void main(String[] args) throws Exception {
		
		CircularQueue queue = new CircularQueue(5);
		
		queue.insert(16);
		queue.insert(32);
		queue.insert(48);
		queue.insert(24);
		queue.insert(40);
		
		queue.display();
		
		System.out.println(queue.remove());
		queue.insert(8);
		queue.display();

	}

}
