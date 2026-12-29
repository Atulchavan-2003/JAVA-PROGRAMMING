package com.atul.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	private int rollNo;
	private String name;
	
	@Autowired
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

	

	public void display() {
		System.out.println("rollNO "+ this.rollNo);
		System.out.println("name "+ this.name);
		System.out.println("name "+ this.address);
		
	}
	
}
