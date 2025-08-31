package com.java.LinkedList;

public class SinglyLinkedList {

	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();
		
		list.insert(10);
		list.insert(20);
		list.insert(30);
		list.print();
		
		list.delete(20);
		list.print();
		
	}
}

 class Node {
	 int data;
	 Node next;
	 
	 //constructor
	 Node(int data) {
		 this.data = data;
		 this.next = null;
	 }
 }
 
 class LinkedList {
	 
	 Node head; //head of the list
	 
	 //insert at the end
	 public void insert(int data) {
		 
		 Node newNode = new Node(data);
		 
		 if (head == null) {
			 head = newNode;
			 return;
		 }
		 
		 Node current = head;
		 
		 while (current.next != null) {
			 current = current.next;
		 }
		 current.next = newNode;
	 }
	 
	 //delete by value
	 public void delete(int data) {
		 
		 if (head == null) {
			 return;
		 }
		 
		 if (head.data == data) {
			 head = head.next;
			 return;
		 }
		 
		 Node current = head;
		 while (current.next != null) {
			 
			 if (current.next.data == data) {
				 current.next = current.next.next;
				 return;
			 }
			 current = current.next;
		 }
	 }
	 
	 //print the list
	 public void print() {
		 
		 Node current = head;
		 
		 while (current != null) {
			 System.out.print(current.data + " -> ");
			 current = current.next;
		 }
		 
		 System.out.println("null");
	 }
 }
 
 
