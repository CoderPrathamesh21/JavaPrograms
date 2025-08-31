package com.java.DesignPatterns.SingletonPattern;

public class Cake implements Cloneable {

		
		private static Cake cake;
		
		//constructor
		private Cake() {
			//way to avoid breaking singleton pattern 
			
			if (cake != null) {
				throw new RuntimeException("You are trying to break singleton pattern");
			}
		}
		
//		//method will create object of this class
//		//lazy way of creating singleton object
//		public static Cake getCake() {
//			
//			if (cake == null) {
//				cake = new Cake();
//			}
//			
//			return cake;
//		}
		
		//for thread safety make use of synchronized block
		public static Cake getCake() {
			if (cake == null) {
				
				synchronized(Cake.class) {
					if (cake == null) {
						cake = new Cake();
					}
				}
				
			}
			
			return cake;
			
		}
		
		@Override
		public Object clone() throws CloneNotSupportedException {
			//return super.clone();
			//solution for object cloning
			return cake;
		}

	}


