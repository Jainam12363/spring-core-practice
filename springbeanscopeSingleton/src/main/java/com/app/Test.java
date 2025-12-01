package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		
		Student s1 = (Student) ap.getBean("stu");
		
		System.out.println(s1);
		
		Student s2  = (Student) ap.getBean("stu");
		
		System.out.println(s2);
		
		
		//in this since it is singleton constructor will be called only once i.e only one object will be created. 
		//but the output of both objects will be same
		
	}

}
