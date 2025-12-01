package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.app.Student;

@Configuration
public class SpringConfig {

	
	@Bean(name="s1")
	@Scope("prototype")
	public Student s() {
		Student stu=new Student();
		stu.setRollno(101);
		stu.setName("Jainam");
		return stu;
	}
}
