package com.java.Adapter;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Program started");
		
		//AppleCharger charger = new ChargerXYZ();
		
		AppleCharger charger = new AdapterCharger(new ChargerABC());
		
		Iphone iphone = new Iphone(charger);
		
		iphone.chargeIphone();

	}

}
