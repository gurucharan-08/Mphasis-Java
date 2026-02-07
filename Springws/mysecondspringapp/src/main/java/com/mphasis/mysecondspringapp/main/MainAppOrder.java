package com.mphasis.mysecondspringapp.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mphasis.mysecondspringapp.config.SpringConfig;
import com.mphasis.mysecondspringapp.service.GreetService;
import com.mphasis.mysecondspringapp.service.OrderService;

public class MainAppOrder {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		OrderService orderService = container.getBean("orderService",OrderService.class);
		
		orderService.placeOrder();
		container.close();
		container.registerShutdownHook();
	}

}
