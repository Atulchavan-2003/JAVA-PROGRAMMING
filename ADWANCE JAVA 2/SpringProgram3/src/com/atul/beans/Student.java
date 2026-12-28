package com.atul.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("101")
	private int rollNo;
	
	@Value("atul")
	private String name ;
	
	@Value("50")
	private float mark;
	
	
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
	public float getMark() {
		return mark;
	}
	public void setMark(float mark) {
		this.mark = mark;
	}
	public void display() {
		System.out.println(
				"rollNo "+ this.rollNo +
				" name "+ this.name +
				"  mark "+ this.mark);
		
		
	}
	
}
