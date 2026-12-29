package com.atul.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.atul.beans.Student;
import com.atul.resources.SpringConfig;

public class Main {

	public static void main(String[] args) {
		System.out.println("hello");
	
		
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
		
		Student s1 = context.getBean(Student.class );
		s1.display();
	}

}
