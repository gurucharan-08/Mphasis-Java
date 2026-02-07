package com.springrestapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.springrestapp.dao.ProductDAO;
import com.springrestapp.model.Product;
@Service("productservice")
public class ProductService {
	
	@Autowired
	private ProductDAO productDAO;

	public List<Product> getAll(){
		return productDAO.findAll();
	}
	
	public Product getById(String code) {
		return productDAO.findById(code);
	}
	public Product SaveProduct (Product p) {
		return productDAO.save(p);
	}
	public Product DeleteProduct(String code) {
		return productDAO.delete(code);
	}
	
	/*
	public Contact save(Contact c) {
		return contactDAO.save(c);
	}
    
	//@Transactional(isolation = Isolation.READ_COMMITTED,propagation = Propagation.REQUIRED)
	public ContactDAO getContactDAO() {
		return contactDAO;
	}
	
	//@Transactional(isolation = Isolation.READ_COMMITTED,propagation = Propagation.REQUIRED)
	

	//@Transactional(isolation = Isolation.READ_COMMITTED,propagation = Propagation.REQUIRED)
	public void setContactDAO(ContactDAO contactDAO) {
		this.contactDAO = contactDAO;
	}
	
	//@Transactional(isolation = Isolation.READ_COMMITTED,propagation = Propagation.REQUIRED)
	public Contact delete(String id) {
		return contactDAO.delete(id);
	}*/
	
}
	