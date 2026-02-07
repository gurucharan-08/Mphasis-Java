package com.mphasis.simplebootapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mphasis.simplebootapp.DAO.ProductDAO;
import com.mphasis.simplebootapp.model.Product;

@Service
public class ProductService {
	
	@Autowired
	private ProductDAO productDAO;
	
	public List<Product> getAllProduct(){
		return productDAO.findAll();
	}

}
