package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		
		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		
		Student s1= (Student) ap.getBean("stu");
		System.out.println(s1);
		
		Student s2= (Student) ap.getBean("stu");
		System.out.println(s2);
		
		
		//here since the spring bean scope is prototype constructor will be called for every object.
		//and also the output will be different
		
		
			
	}

}
