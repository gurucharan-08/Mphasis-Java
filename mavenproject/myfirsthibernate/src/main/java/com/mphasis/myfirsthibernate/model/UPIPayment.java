package com.mphasis.myfirsthibernate.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
//@DiscriminatorValue("UPI")
public class UPIPayment extends Payment{
	private String upiid;
	private String Paymentapp;
	public UPIPayment() {
		// TODO Auto-generated constructor stub
	}
	public String getUpiid() {
		return upiid;
	}
	public void setUpiid(String upiid) {
		this.upiid = upiid;
	}
	public String getPaymentapp() {
		return Paymentapp;
	}
	public void setPaymentapp(String paymentapp) {
		Paymentapp = paymentapp;
	}
	
	

}
