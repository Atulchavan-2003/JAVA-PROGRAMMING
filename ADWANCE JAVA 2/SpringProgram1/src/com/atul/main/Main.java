package com.atul.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.atul.beans.Student;

public class Main {

	public static void main(String[] args) {
		 String config_loc ="/com/atul/resources/applicationContext.xml";
		 ApplicationContext context = new ClassPathXmlApplicationContext(config_loc);
		 
		 Student s1 = (Student)context.getBean("stdId");
		 s1.display();

	}
	
	//1. spring-beans
	//2. spring-context
    //3. spring-core
	//4. spring-logging
	//5  spring-expression

}
