package com.java.LinkedList;


public class LengthOfCycleInLL {
	
	class Node {
			
			int val;
			Node next;
			
			public Node(int val) {
				this.val = val;
			}
			
			public Node(int val, Node next) {
				this.val = val;
				this.next = next;
			}
		}
	
		public int lengthOfCycle(Node head) {
			
			Node slow = head;
			Node fast = head;
			
			while (fast != null && fast.next != null) {
				slow = slow.next;
				fast = fast.next.next;
				
				if (slow == fast) {
					//calculate the length
					Node temp = slow;
					int length = 0;
					
					do {
						temp = temp.next;
						length++;
					} while (temp != slow);
					
					return length;
				}
			}
			
			return 0;
		}
	
	}
