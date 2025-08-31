package com.java.LinkedList;

public class MainCircular {

	public static void main(String[] args) {
		
		CircularLL list = new CircularLL();
		
		list.insert(18);
		list.insert(7);
		list.insert(21);
		list.insert(33);
		
		list.display();
		
		list.delete(21);
		list.display();
		
	

	}

}
