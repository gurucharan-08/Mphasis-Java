package com.mphasis.myfirsthibernate.model;

import java.time.LocalDate;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
@Entity
//@DiscriminatorValue("CARD")
public class CardPayment extends Payment {
	private String cardno;
	private String name;
	private LocalDate expiry;
	public String getCardno() {
		return cardno;
	}
	public void setCardno(String cardno) {
		this.cardno = cardno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getExpiry() {
		return expiry;
	}
	public void setExpiry(LocalDate expiry) {
		this.expiry = expiry;
	}
public CardPayment() {
	// TODO Auto-generated constructor stub
}
}
