package com.mphasis.myfirsthibernate.costomer;



import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
@Entity
@Table(name = "shop_customers"

,uniqueConstraints = {
    @UniqueConstraint(name = "email_unique", columnNames = {"email"})
},
indexes = {
    @Index(name = "phone_idx", columnList = "phone_number")
}
)
public class Customer {
	
	@Id
	
	private long customerId;
	private String email;
	private String fullName;
	private String phoneNumber;
	private LocalDate registrationDate;
	
	
	public Customer() {
		// TODO Auto-generated constructor stub
	}
	public Customer(long customerId, String email, String fullName, String phoneNumber, LocalDate registrationDate) {
		super();
		this.customerId = customerId;
		this.email = email;
		this.fullName = fullName;
		this.phoneNumber = phoneNumber;
		this.registrationDate = registrationDate;
	}
	
	public long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getFullName() {
		return fullName;
	}
	
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public LocalDate getRegistrationDate() {
		return registrationDate;
	}
	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}
	
	
}
