package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		Animal animal= (Animal) ap.getBean("an");
		
		System.out.println(animal);
		
		Person person= (Person) ap.getBean("per");
		
		System.out.println(person);
		

	}

}
