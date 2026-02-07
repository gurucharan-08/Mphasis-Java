package com.mphasis.myfirstspring.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mphasis.myfirstspring.model.Product;

public class MainAppProduct {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext container = new ClassPathXmlApplicationContext("spring-config.xml");
		
		Product p= container.getBean("product",Product.class);
		p.setPrice(2000);
		System.out.println(p.getId()+","+p.getName()+","+p.getPrice()+","+p.getColorvariants());
		
		Product p2= container.getBean("product",Product.class);
		p2.setName("charan");
		System.out.println(p2.getId()+","+p2.getName()+","+p2.getPrice()+","+p2.getColorvariants());
		
		container.close();
		container.registerShutdownHook();
	}

}
