package com.mphasis.mysecondspringapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.mphasis.mysecondspringapp.service.EmailService;
import com.mphasis.mysecondspringapp.service.GreetService;
import com.mphasis.mysecondspringapp.service.OrderService;

@Configuration
@ComponentScan(basePackages = {"com.mphasis.mysecondspringapp"})
public class SpringConfig {
/*
@Bean("greetService")
@Scope("singleton")
public GreetService greetService() {
	return new GreetService();
}
*/

@Bean
@Scope("singleton")
public EmailConfig emailConfig() {
	EmailConfig ec= new EmailConfig();
	ec.setIp("192.168.12.2");
	ec.setToken("ABCD@#123");
	return ec;
}

@Bean
@Scope("singleton")
public EmailService emailService() {
	EmailService es=new EmailService();
	es.setEmailconfig(emailConfig());
	return es;
}
@Bean
@Scope("singleton")
public OrderService orderService() {
	return new OrderService(emailService());
}

}
