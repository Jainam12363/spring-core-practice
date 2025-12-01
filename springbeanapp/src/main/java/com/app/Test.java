package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		
		Student student= (Student) ap.getBean("stu");
		
		System.out.println(student);
		
		student.display();
	}

}
