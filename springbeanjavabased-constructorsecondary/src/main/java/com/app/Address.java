package com.app;

public class Address {

	private int pincode;
	private String cityname;
	public Address(int pincode, String cityname) {
		super();
		this.pincode = pincode;
		this.cityname = cityname;
	}
	public int getPincode() {
		return pincode;
	}
	public String getCityname() {
		return cityname;
	}
	
}
