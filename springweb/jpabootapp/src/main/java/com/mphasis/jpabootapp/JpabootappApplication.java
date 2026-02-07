package com.mphasis.jpabootapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mphasis.jpabootapp.DAO.ProductDAO;
import com.mphasis.jpabootapp.model.ProductModel;


@SpringBootApplication
public class JpabootappApplication {

	
	@Autowired
	private ProductDAO productDAO;

	public static void main(String[] args) {
		SpringApplication.run(JpabootappApplication.class, args);
	}
	/*
	@Bean
	CommandLineRunner runner() {
		return (args) ->{
			
			System.out.println("Hello..");
			for(ProductModel p: productDAO.findAll()) {
				System.out.println(p);
			}
			
			System.out.println(productDAO.findByName("gun"));
		};*/


}