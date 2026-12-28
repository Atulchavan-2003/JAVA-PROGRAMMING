package com.atul.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.atul.beans.Student;

public class Main {

	public static void main(String[] args) {
		System.out.println("hello");
		String path ="/com/atul/resources/applicationContext.xml";	
		
		ApplicationContext context = new ClassPathXmlApplicationContext(path);
		
		Student s1 = (Student) context.getBean("stdId");
		s1.display();
	}

}
