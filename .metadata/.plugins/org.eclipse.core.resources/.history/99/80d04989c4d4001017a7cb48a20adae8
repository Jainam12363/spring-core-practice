package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.Student;
import com.app.config.SpringConfig;

public class Test {

	public static void main(String[] args) {

		
		ApplicationContext ap=new AnnotationConfigApplicationContext(SpringConfig.class);
		
//		1) both constructors will be called by single object since singleton
//		Student stu1=(Student) ap.getBean("s1");
//		System.out.println(stu1);
		
		//2)since this is prototype only s2 bean's constructor will be called
		Student stu2=(Student) ap.getBean("s2");
		System.out.println(stu2);
	}

}
