package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		
		User user= (User) ap.getBean("us");
		
		System.out.println(user);
		
		user.displayName();
	}

}
