package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.Student;
import com.app.config.SpringConfig;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext ap=new AnnotationConfigApplicationContext(SpringConfig.class);
		
//		Student stu=(Student) ap.getBean("s"); //1) without naming
		
		Student stu= (Student) ap.getBean("s1"); //if we are adding name to the bean then we have to call the bean by the name and not by method name
		System.out.println(stu);
	}

}
