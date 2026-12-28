package com.atul.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.atul.beans.Student;

public class Main {

	public static void main(String[] args) {
		
		String resource_file = "/com/atul/resources/applicationContext.xml";
		System.out.println("hello");
		ApplicationContext context = new ClassPathXmlApplicationContext(resource_file);
		
		Student s1 = (Student)context.getBean("student");
		s1.display();
		
	}

}
