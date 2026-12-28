package com.atul.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.atul.beans.Student;

@Configuration
public class SpringConfigFile {
	 
	@Bean("stdobj")
	public Student createobj() {
		Student s1 = new Student();
		s1.setEmail("atul@gmail.com");
		s1.setName("atul");
		s1.setRollno(5);
		return s1;
	}
	
	@Bean("stdobj2")
	public Student createobj1() {
		Student s1 = new Student();
		s1.setEmail("rahul@gmail.com");
		s1.setName("rahul");
		s1.setRollno(10);
		return s1;
	}
}
