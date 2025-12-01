package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.model.Animal;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext ap=new ClassPathXmlApplicationContext("beans.xml");
		Animal a=(Animal) ap.getBean("an");
		
		Animal animal= ap.getBean(Animal.class);
		
		System.out.println(a.getAnimalid());
		System.out.println(a.getName());
		System.out.println(a.getBr().getBreedname());
		System.out.println(animal.getMymap());
	}

}
