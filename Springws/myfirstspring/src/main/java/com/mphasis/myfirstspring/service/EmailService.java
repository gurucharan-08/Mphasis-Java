package com.mphasis.myfirstspring.service;

public class EmailService {
	private EmailConfig emailConfig;

	public EmailConfig getEmailConfig() {
		return emailConfig;
	}

	public void setEmailConfig(EmailConfig emailConfig) {
		this.emailConfig = emailConfig;
	}
	
	
	public void sendemail() {
		System.out.println("Email Sent.......");
	}
	public EmailService() {
		
	}
}
