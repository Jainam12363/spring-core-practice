package com.app.model;

public class Address {
	
	private int pincode;
	private String areaname;
	public Address(int pincode, String areaname) {
		super();
		this.pincode = pincode;
		this.areaname = areaname;
	}
	public int getPincode() {
		return pincode;
	}
	public String getAreaname() {
		return areaname;
	}
	
	

}
