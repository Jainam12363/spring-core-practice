package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.model.Student;

public class Test {

	public static void main(String[] args) {

		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		Student s= (Student) ap.getBean("stu");
		System.out.println(s.getRollno());
		System.out.println(s.getName());
		System.out.println(s.getMarks());
		System.out.println(s.getAdr().getCityname());
		System.out.println(s.getAdr().getPincode());
		
	}

}
