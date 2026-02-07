package com.mphasis.jpabootapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mphasis.jpabootapp.DAO.ProductDAO;
import com.mphasis.jpabootapp.model.ProductModel;



@Service
public class ProductService {
	@Autowired
	private ProductDAO productDAO;
	
	public List<ProductModel> getAllProduct(){
		return productDAO.findAll();
	}
	
	public ProductModel getByCode(String code){
		return productDAO.findByCode(code);
		
	}
	
	public void Delete(String code){
		 productDAO.deleteById(code);
		
	}
	
	public ProductModel Save(ProductModel p){
		return productDAO.save(p);
	}
	
	
	
	

}
