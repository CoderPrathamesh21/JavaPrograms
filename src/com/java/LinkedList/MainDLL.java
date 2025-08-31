package com.java.LinkedList;

public class MainDLL {

	public static void main(String[] args) {
		
		DoublyLL list = new DoublyLL();
		
		list.insertFirst(12);
		list.insertFirst(18);
		list.insertFirst(22);
		list.insertFirst(27);
		
		list.display();
		
		list.insertLast(21);
		list.display();
		
		list.insertAfter(18, 25);
		list.display();
		
		list.insert(31, 2);
		list.display();
		
		System.out.println(list.deleteFirst());
		list.display();
		
		System.out.println(list.deleteLast());
		list.display();
	}

}
