package com.app.model;

public class Student {
	
	private int rollno;
	private Address adr;
	public Student(int rollno, Address adr) {
		super();
		this.rollno = rollno;
		this.adr = adr;
	}
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", adr=" + adr + "]";
	}

}
