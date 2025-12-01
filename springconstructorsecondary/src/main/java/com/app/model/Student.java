package com.app.model;

public class Student {
	
	private int rollno;
	private String name;
	private Address adr;
	public Student(int rollno, String name, Address adr) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.adr = adr;
	}
	public int getRollno() {
		return rollno;
	}
	public String getName() {
		return name;
	}
	public Address getAdr() {
		return adr;
	}

}
