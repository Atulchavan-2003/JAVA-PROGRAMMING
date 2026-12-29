package com.atul.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.atul.beans.Address;
import com.atul.beans.Student;

@Configuration
public class SpringConfig {
	
	   @Bean
	 public Address createAddrObj() {
		  Address addr = new Address();
		  
		  addr.setCity("chalisgoan");
		  addr.setHouseNo(10);
		  addr.setPincode(424001);
		  
		  return addr;
	  }
	  
	   @Bean
	 public Student createObj() {
		 Student std = new Student();
		 
		 std.setName("Atul");
		 std.setRollNo(102);
//		 std.setAddress(createAddrObj());
		 
		 return std;
	 }
}
