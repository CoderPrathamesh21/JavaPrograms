package com.java.LinkedList;

public class DoublyLL {
	
	private Node head;
	private int size;
	
	public DoublyLL() {
		this.size = 0;
	}
	
	class Node {
		private int value;
		private Node next;
		private Node prev;
		
		public Node(int value) {
			this.value = value;
		}

		public Node(int value, Node next) {
			this.value = value;
			this.next = next;
			
		}
		
		public Node(int value, Node next, Node prev) {
			this.value = value;
			this.next = next;
			this.prev = prev;
		}
	}
	
	public void insertFirst(int value) {
		
		Node node = new Node(value);
		
		node.next = head;
		node.prev = null;
		
		if (head != null) {
			head.prev = node;
		}
		head = node;
	}
	
	public void insertLast(int value) {
		
		Node node = new Node(value);
		Node last = head;
		node.next = null;
		
		if (head == null) {
			node.prev = null;
			head = node;
			return;
		}
		
		while (last.next != null) {
			last = last.next;
		}
		
		last.next = node;
		node.prev= last;
	}
	
	public Node find(int value) {
		
		Node node = head;
		
		while (node != null) {
			
			if (node.value == value) {
				return node;
			}
			node = node.next;
		}
		
		return null;
	}
	
	public void insert(int value, int index) {
		
		if (index == 0) {
			insertFirst(value);
			return;
		}
		
		if (index == size) {
			insertLast(value);
			return;
		}
		
		Node temp = head;
		
		for(int i=1; i<index; i++) {
			temp = temp.next;
		}
		
		Node node = new Node(value, temp.next);
		temp.next = node;
	}
	
	public void insertAfter(int after, int value) {
		
		Node p = find(after);
		
		if (p == null) {
			System.out.println("Node does not exists.");
			return;
		}
		
		Node node = new Node(value);
		
		node.next = p.next;
		node.prev = p;
		p.next = node;
		
		if (node.next != null) {
			node.next.prev = node;
		}
	}
	
	public int deleteFirst() {
		
		int value = head.value;
		
		if (head.next != null) {
			head = head.next;
			head.prev = null;
		}
		else {
			head = null;
		}
		return value;
	}
	
	public int deleteLast() {
		
		if (size <= 1) {
			return deleteFirst();
		}
		
		Node temp = head;
		
		while (temp.next != null) {
			temp = temp.next;
		}
		
		int value = temp.value;
		
		temp = null;
		
		return value;
	}
	
	public void display() {
		
		Node node = head;
		Node last = null;
		
		while (node != null) {
			System.out.print(node.value + " -> ");
			last = node;
			node = node.next;
		}
		System.out.println("END");
		
		System.out.println("Print in reverse!!!");
		
		while (last != null) {
			System.out.print(last.value + " -> ");
			last = last.prev;
		}
		System.out.println("START");
	}
	

}
