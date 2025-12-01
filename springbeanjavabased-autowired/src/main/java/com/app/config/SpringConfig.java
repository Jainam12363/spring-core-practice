package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.app.Address;
import com.app.Student;

@Configuration
public class SpringConfig {
	
	@Bean(name="s1")
	public Student s() {
		Student stu=new Student();
		stu.setRollno(101);
		stu.setName("Jainam");
//		stu.setAdr(a());   //this is not required here since it is autowired
		return stu;
	}
	
	@Bean(name="a1")
	public Address a() {
		Address adr=new Address();
		adr.setPincode(12345);
		adr.setCityname("Pune");
		return adr;
	}
}
