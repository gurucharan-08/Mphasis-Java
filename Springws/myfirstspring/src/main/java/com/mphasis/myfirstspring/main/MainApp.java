package com.mphasis.myfirstspring.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mphasis.myfirstspring.service.GreetService;
import com.mphasis.myfirstspring.service.OrderService;

public class MainApp {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext container=new ClassPathXmlApplicationContext("spring-config.xml");
		/*
		GreetService greetService = container.getBean("greetService",GreetService.class);
		String res = greetService.greet();
		System.out.println(res);
		*/
		OrderService orderService= container.getBean("orderService",OrderService.class);
		orderService.placeOrder();
		
		container.close();
		container.registerShutdownHook();
}
}