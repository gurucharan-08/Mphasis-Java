package com.mphasis.jpabootapp.DAO;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mphasis.jpabootapp.model.ProductModel;

@Repository
public interface ProductDAO extends CrudRepository<ProductModel, String> {
	//should be empty
	//change the class int interface
	//add @Repository
	//then extend them to CrudRepository<moldel name, primary key type>
	//if any new method is required we have to just delare it 
	
	public List<ProductModel> findAll();
	public ProductModel findByName(String name);
	public ProductModel findByNameAndPrice(String name , String price);
	public ProductModel findByCode(String code);
	public void deleteById(String code);
	
}
