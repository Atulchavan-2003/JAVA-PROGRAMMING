package com.atul.beans;

public class Student {
	private int rollNo;
	private String name;
	private Address address;
	

	public Student(int rollNo, String name, Address address) {
		
		this.rollNo = rollNo;
		this.name = name;
		this.address = address;
	}

	public void display() {
		System.out.println("rollNO "+ this.rollNo);
		System.out.println("name "+ this.name);
		System.out.println("name "+ this.address);
		
	}
	
}
