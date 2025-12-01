package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.Student;
import com.app.config.SpringConfig;

public class Test {

	public static void main(String[] args) {

		ApplicationContext ap=new AnnotationConfigApplicationContext(SpringConfig.class); 
		Student s= (Student) ap.getBean("s1");
		System.out.println(s.getRollno());
		System.out.println(s.getName());
		System.out.println(s.getAdr().getPincode());
		System.out.println(s.getAdr().getCityname());
	}

}
