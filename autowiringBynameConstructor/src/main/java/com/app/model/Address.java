package com.app.model;

public class Address {
	private String areaname;

	public Address(String areaname) {
		super();
		this.areaname = areaname;
	}

	@Override
	public String toString() {
		return "Address [areaname=" + areaname + "]";
	}

}
