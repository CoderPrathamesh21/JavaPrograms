package com.java.Adapter;

public class Iphone {
	
	private AppleCharger appleCharger;
	
	
	public Iphone(AppleCharger appleCharger) {
		super();
		this.appleCharger = appleCharger;
	}



	public void chargeIphone() {
		
		appleCharger.chargePhone();
	}

}
