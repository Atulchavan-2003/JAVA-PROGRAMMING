package com.atul.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	int rollNo;
	String name;
	
	@Autowired
	Subject subject;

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
		
		System.out.println(" rollNo "+this.rollNo +
				" name "+ this.name +
				" Subject "+ this.subject);
		
	}
	
	
}
