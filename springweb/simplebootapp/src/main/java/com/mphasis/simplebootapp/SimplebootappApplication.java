package com.mphasis.simplebootapp;

import java.beans.BeanProperty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mphasis.simplebootapp.model.Product;
import com.mphasis.simplebootapp.service.GreetingService;
import com.mphasis.simplebootapp.service.ProductService;

@SpringBootApplication
public class SimplebootappApplication {
	
	@Autowired
	private GreetingService gs;
	@Autowired
	private ProductService productService;

	public static void main(String[] args) {
		SpringApplication.run(SimplebootappApplication.class, args);
		//System.out.println("Welcome To Spring !!!");
	}
	
	
@Bean
CommandLineRunner runner() {
	return (args) ->{
		System.out.println(gs.greet());
		
		System.out.println("$$$$$$$$$$--------^^^^^^^^^^^^^^^^----*************----!!!!!!!!!-=-=-=-=%%%%%%%-=-=--=@@@@@@@@=-=-##########-=-=-=-=-%%%%%%%%%%%=-=-=-");
		for(Product p: productService.getAllProduct()) {
			System.out.println(p);
		}
	};
}

}
