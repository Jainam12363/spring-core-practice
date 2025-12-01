package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.Student;
import com.app.config.SpringConfig;

public class Test {

	public static void main(String[] args) {

		ApplicationContext ap=new AnnotationConfigApplicationContext(SpringConfig.class);
		Student stu=(Student) ap.getBean("s1");
		
		System.out.println(stu.getRollno());
		System.out.println(stu.getName());
	}

}
