package com.atul.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.atul.beans.Address;
import com.atul.beans.Student;

@Configuration
public class SpringConfig {
	
	   @Bean
	  Address addrId() {
		  Address addr = new Address();
		  addr.setCity("chalisgoan");
		  addr.setHouseNo(10);
		  addr.setPincode(424001);
		  
		  return addr;
	  }
	  
	   @Bean
	  Student stdId() {
		  Student s1 = new Student();
		  s1.setRollNo(4);
		  s1.setName("Atul");
		  s1.setAddress(addrId());
		  
		  
		  return s1;
	  }
}
