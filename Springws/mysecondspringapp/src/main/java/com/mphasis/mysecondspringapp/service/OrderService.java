package com.mphasis.mysecondspringapp.service;

public class OrderService {
	private EmailService emailService;

	

	public OrderService(EmailService emailService) {
	
		this.emailService = emailService;
	}



	public EmailService getEmailService() {
		return emailService;
	}

	public void setEmailService(EmailService emailService) {
		this.emailService = emailService;
	}
	
	public void placeOrder() {
		System.out.println("Order Placed.........");
		emailService.sendMail();

	}

}
