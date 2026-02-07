package com.mphasis.mysecondspringapp.service;

import com.mphasis.mysecondspringapp.config.EmailConfig;

public class EmailService {
	private EmailConfig emailconfig;
	
	public void sendMail() {
		System.out.println("Mail Sent ..."+emailconfig.getIp()+","+emailconfig.getToken());;
	}
	public EmailConfig getEmailconfig() {
		return emailconfig;
	}
	public void setEmailconfig(EmailConfig emailconfig) {
		this.emailconfig = emailconfig;
	}
	
	

}
