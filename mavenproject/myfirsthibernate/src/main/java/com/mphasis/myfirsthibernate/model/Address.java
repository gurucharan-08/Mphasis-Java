package com.mphasis.myfirsthibernate.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
	@Column(name="addr",length = 20)
	private String addr;
	@Column(name="city",length = 20)
	private String city;
	@Column(name="pin",length = 20)
	private String pin;
	
public Address() {
	// TODO Auto-generated constructor stub
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public String getPin() {
	return pin;
}
public void setPin(String pin) {
	this.pin = pin;
}
public String getAdd() {
	return addr;
}
public void setAdd(String addr) {
	this.addr = addr;
}
public Address(String addr,String city, String pin) {
	super();
	this.city = city;
	this.pin = pin;
	this.addr = addr;
}
@Override
public int hashCode() {
	return Objects.hash(addr, city, pin);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Address other = (Address) obj;
	return Objects.equals(addr, other.addr) && Objects.equals(city, other.city) && Objects.equals(pin, other.pin);
}



}
