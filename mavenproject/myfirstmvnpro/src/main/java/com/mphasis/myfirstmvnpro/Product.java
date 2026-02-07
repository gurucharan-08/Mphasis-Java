package com.mphasis.myfirstmvnpro;

import java.util.ArrayList;
import java.util.List;

public class Product {
	
	private String id;
	private String name;
	private List<Category> categories = new ArrayList<Category>();
	
	
	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	private double price;
	
	
	
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	
	public Product(String id, String name, double price) {
		
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public Product() {
	
	}
	
	

}
