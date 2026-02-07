package com.mphasis.jpabootapp.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class ProductModel {
	
	
	
	@Override
	public String toString() {
		return "code=" + code + ", name=" + name + ", price=" + price + "";
	}
	@Id
	@Column(name = "code" ,length =5)
	private String code;
	@Column(name = "name" ,length =20)
	private String name;
	@Column(name = "price")
	private int price;
	 public ProductModel() {
		// TODO Auto-generated constructor stub
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public ProductModel(String code, String name, int price) {
		
		this.code = code;
		this.name = name;
		this.price = price;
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
		ProductModel other = (ProductModel) obj;
		return Objects.equals(code, other.code);
	}
	
	
	 

}
