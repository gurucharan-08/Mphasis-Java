package com.mphasis.springaopapp.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mphasis.springaopapp.config.SpringConfig;
import com.mphasis.springaopapp.service.DiscountService;
import com.mphasis.springaopapp.service.OrderService;
import com.mphasis.springaopapp.service.TaxService;

public class MainApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext container =
				new AnnotationConfigApplicationContext(SpringConfig.class);
		OrderService orderService= container.getBean("orderService",OrderService.class);
		TaxService taxService = container.getBean("taxService",TaxService.class);
		DiscountService discountService= container.getBean("discountService",DiscountService.class);
		taxService.compute();
		discountService.compute();
		orderService.placeOrder();
		container.close();
		container.registerShutdownHook();
	}
}
