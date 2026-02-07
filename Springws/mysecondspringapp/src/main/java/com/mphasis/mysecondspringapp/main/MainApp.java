package com.mphasis.mysecondspringapp.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mphasis.mysecondspringapp.config.SpringConfig;
import com.mphasis.mysecondspringapp.service.GreetService;

public class MainApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		GreetService greetService= container.getBean("greetService",GreetService.class);
		
		System.out.println(greetService.greet());
		container.close();
		container.registerShutdownHook();
	}

}
