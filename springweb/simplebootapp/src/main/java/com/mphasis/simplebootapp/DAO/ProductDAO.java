package com.mphasis.simplebootapp.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mphasis.simplebootapp.model.Product;
@Repository
public class ProductDAO {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public List<Product> findAll(){
		String sql ="select * from products";
		return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Product.class));
	}
	/*
	public Product findById(String code){
		String sql= "select * from products where code = ?";
		Object params[] = { code };
		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<Product>(Product.class),params);
		
	}
	
	public Product save(Product p) {
		String sql="insert into products(code,name,price) values(?,?,?)";
		Object params[] = {p.getCode(),p.getName(),p.getPrice()};
		int n = jdbcTemplate.update(sql,params);
		if(n>0) {
			return p;
		}else {
			return null;
			
		}
		
	}
	
	
	public Product delete(String code) {
		String sql= "delete from products where code = ?";
		Object params[] = { code};
		Product p = findById(code);
		int n = jdbcTemplate.update(sql,params);
		if(n>0) {
			return p;
		}else {
			return null;
			
		}
	}
	*/
	

}
