package com.atul.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.atul.beans.Student;
import com.atul.beans.Subject;

@Configuration
public class SpringConfig {
	 
	@Bean
	Subject createSubObj() {
	  List<String> list = new ArrayList<String>();
	  list.add("java");
	  list.add("python");
	  list.add("c++");
	  Subject sub = new Subject();
	  
	  sub.setSub(list);
	  
	  return sub;
	}
	
	@Bean
	Student createStdObj() 
	{
		Student s1 = new Student();
		s1.setRollNo(102);
		s1.setName("Atul");
		
		return s1;
		
	}
	
}
