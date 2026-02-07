package com.mphasis.myfirstspring.service;

public class OrderService {
	private EmailService emailService = null;

	public EmailService getEmailService() {
		return emailService;
	}

	public void setEmailService(EmailService emailService) {
		this.emailService = emailService;
	}
	
	public void placeOrder() {
		System.out.println("Order Placed.....");
		emailService.sendemail();
	}
	
	
public OrderService() {
	// TODO Auto-generated constructor stub
}
}
