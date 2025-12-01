package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.app.Student;

@Configuration
public class SpringConfig {
	
	
	//1) defaultly it is singleton so both constructor(beans will be created) will be called as soon as SpringConfig.class is called
	
//	@Bean(name="s1")
//	public Student s() {
//		Student stu=new Student();
//		return stu;
//	}
//	
//	@Bean(name="s2")
//	public Student student() {
//		Student stu=new Student();
//		return stu;
//	}
	
	
	@Bean(name="s1")
	@Scope("prototype")
	public Student s() {
		Student stu=new Student();
		return stu;
	}
	
	@Bean(name="s2")
	@Scope("prototype")
	public Student student() {
		Student stu=new Student();
		return stu;
	}
}
