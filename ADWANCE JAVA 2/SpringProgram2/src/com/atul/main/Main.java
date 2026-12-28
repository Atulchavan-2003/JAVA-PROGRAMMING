package com.atul.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.atul.beans.Student;
import com.atul.resources.SpringConfigFile;

public class Main {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
	
//		Student s1 =(Student) context.getBean(Student.class);
//		s1.display();
		
		Student s1 = (Student) context.getBean("stdobj");
		s1.display();
		
		Student s2 = (Student) context.getBean("stdobj2");
		s2.display();
	}

}
