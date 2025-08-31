package com.java.Prototype;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.out.println("Creating objects using prototype design pattern");
		
		NetworkConnection nc = new NetworkConnection();
		
		nc.setIp("192.168.31.1");
		nc.loadComplexData();
		
		//System.out.println(nc);
		
		// we want new object of network connection
		
		try {
			NetworkConnection nc2 = (NetworkConnection) nc.clone();
			NetworkConnection nc3 = (NetworkConnection) nc.clone();
			
			System.out.println(nc);
			
			nc.getDomains().remove(0);
			
			System.out.println(nc);
			System.out.println(nc2);
			System.out.println(nc3);
		}
		catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
	}

}
