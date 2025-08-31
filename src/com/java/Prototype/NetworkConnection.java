package com.java.Prototype;

import java.util.ArrayList;
import java.util.List;

public class NetworkConnection implements Cloneable {
	
	public String ip;
	public String complexData;
	
	//implementing shallow and Deep copy
	
	private List<String> domains = new ArrayList<>();
	
	
	public String getIp() {
		return ip;
	}
	
	public void setIp(String ip) {
		this.ip = ip;
	}
	
	public String getComplexData() {
		return complexData;
	}
	
	public void setComplexData(String complexData) {
		this.complexData = complexData;
	}
	
	
	public List<String> getDomains() {
		return domains;
	}

	public void setDomains(List<String> domains) {
		this.domains = domains;
	}

	public void loadComplexData() throws InterruptedException {
		//this data will take 5 mins to load
		this.complexData = "Complex connection data";
		
		domains.add("www.pics.com");
		domains.add("www.songs.com");
		domains.add("www.movies.com");
		
		Thread.sleep(3000);
	}

	@Override
	public String toString() {
		return this.ip + " : " + this.complexData + " : " + this.domains;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		//logic for cloning
		NetworkConnection nc = new NetworkConnection();
		
		nc.setIp(this.getIp());
		nc.setComplexData(this.getComplexData());
		
		for (String d : this.getDomains()) {
			nc.getDomains().add(d);
			
		}
		
		return nc;
	}
	
	

}
