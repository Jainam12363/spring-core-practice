package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.app.Student;

@Configuration
public class SpringConfig {
	
	
//	1) without naming
//	@Bean
//	public Student s() {
//		Student stu=new Student();
//		return stu;
//	}
	
	
	@Bean(name="s1")
	public Student s() {
		Student stu=new Student();
		return stu;
	}
	
	
	

}
