package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.app.Address;
import com.app.Student;

@Configuration
public class SpringConfig {

	@Bean(name="s1")
	public Student s() {
		Student stu=new Student(101,"Jainam",a());
		return stu;
	}
	
	@Bean(name="a1")
	public Address a() {
		Address adr=new Address(12345,"Pune");
		return adr;
	}
}
