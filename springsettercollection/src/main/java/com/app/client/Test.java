package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.model.MyCollection;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		MyCollection c=(MyCollection) ap.getBean("col");
		
		System.out.println(c.getMylist());
		System.out.println(c.getMyset());
		System.out.println(c.getMymap());
	}

}
