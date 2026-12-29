package com.atul.beans;

import java.util.List;

public class Subject{
	List<String> sub;
	
	
	public List<String> getSub() {
		return sub;
	}

	public void setSub(List<String> sub) {
		this.sub = sub;
	}

	@Override
	public String toString() {
		return "Subject [sub=" + sub + "]";
	}

	
	 
}
