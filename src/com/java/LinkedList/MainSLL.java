package com.java.LinkedList;

public class MainSLL {

	public static void main(String[] args) {
		
		SinglyLL list = new SinglyLL();
		
		list.insertFirst(4);
		list.insertFirst(6);
		list.insertFirst(9);
		list.insertFirst(13);
		list.display();
		
		list.insertLast(18);
		list.insert(10, 3);
		
		list.display();
		System.out.println("Element deleted: " + list.deleteFirst());
		list.display();
		
		System.out.println("Element deleted: " + list.delete(2));
		list.display();
		
		System.out.println("Element deleted: " + list.deleteLast());
		list.display();

	}

}
