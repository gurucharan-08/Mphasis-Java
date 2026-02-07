package com.mphasis.myfirstspring.model;

import java.util.ArrayList;
import java.util.List;

public class Product {
	
	private String id;
	private String name;
	private int price;
	
	private List<String> colorvariants= new ArrayList<String>();
	
	public List<String> getColorvariants() {
		return colorvariants;
	}
	public void setColorvariants(List<String> colorvariants) {
		this.colorvariants = colorvariants;
	}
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
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Product() {
		// TODO Auto-generated constructor stub
	}
	
	

}
