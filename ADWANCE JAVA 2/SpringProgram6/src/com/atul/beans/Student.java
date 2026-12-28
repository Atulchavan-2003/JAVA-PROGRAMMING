package com.atul.beans;

public class Student {
	private int rollNo;
	private String name;
	private Address address;
	

	

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public void display() {
		System.out.println("rollNO "+ this.rollNo);
		System.out.println("name "+ this.name);
		System.out.println("name "+ this.address);
		
	}
	
}
