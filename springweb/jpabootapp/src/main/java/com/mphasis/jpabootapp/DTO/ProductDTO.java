package com.mphasis.jpabootapp.DTO;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;

public class ProductDTO  implements Serializable{//DTO Are data carriers , it can have same or more components as respect to the main data
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3091925516466496726L;
	private String code;
	private String name;
	private int price;
	
	public ProductDTO() {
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

	public ProductDTO(String code, String name, int price) {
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
		ProductDTO other = (ProductDTO) obj;
		return Objects.equals(code, other.code);
	}
	
	
	
	
	
	
		
}
