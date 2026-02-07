package com.springrestapp.model;

import java.util.Objects;

public class Product {
	private int price;
	private String name;
	private String code;
	
	 public Product() {
		// TODO Auto-generated constructor stub
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Override
	public int hashCode() {
		return Objects.hash(code);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(code, other.code);
	}

	@Override
	public String toString() {
		return "Product [price=" + price + ", name=" + name + ", code=" + code + "]";
	}

	public Product(int price, String name, String code) {
		
		this.price = price;
		this.name = name;
		this.code = code;
	}
	 
	 

}
