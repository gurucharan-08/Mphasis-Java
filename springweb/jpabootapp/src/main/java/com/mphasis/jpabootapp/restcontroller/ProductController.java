package com.mphasis.jpabootapp.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.jpabootapp.DTO.ProductDTO;
import com.mphasis.jpabootapp.model.ProductModel;
import com.mphasis.jpabootapp.service.ProductService;

@RestController
@RequestMapping(value = "/api/v1")
public class ProductController {
	@Autowired
	private ProductService productService;
	
	@GetMapping("/products")
	public ResponseEntity<List<ProductDTO>> getProducts(){
		List<ProductDTO> dtos = new ArrayList<ProductDTO>();
		List<ProductModel> models = productService.getAllProduct();
		for(ProductModel p: models) 
			dtos.add(new ProductDTO(p.getCode(),p.getName(),p.getPrice()));
			
		return ResponseEntity.ok(dtos);
		// first we get as dto but we are trying to print as model so we need to change as dto
		}
	
	

@GetMapping("/products/get/{code}")
public ResponseEntity<ProductDTO> getByCode(@PathVariable String code) {
    ProductModel model = productService.getByCode(code);
    if (model == null) {
        return ResponseEntity.notFound().build();
    }
    ProductDTO dto = new ProductDTO(model.getCode(), model.getName(), model.getPrice());
    return ResponseEntity.ok(dto);
}


@DeleteMapping("/products/delete/{code}")
public ResponseEntity<ProductDTO> deleteByCode(@PathVariable String code) {
	ProductModel model = productService.getByCode(code);
	ProductDTO dto = new ProductDTO(model.getCode(), model.getName(), model.getPrice());// returns deleted entity or null
	productService.Delete(code);
    if (model == null) {
        return ResponseEntity.notFound().build();
    }
    //ProductDTO dto = new ProductDTO(model.getCode(), model.getName(), model.getPrice());
    return ResponseEntity.ok(dto); // 200 with deleted resource
}

@PostMapping("/products/add")
public ResponseEntity<ProductDTO> add(@RequestBody ProductDTO pdto) {
	ProductModel model =  new ProductModel(pdto.getCode(), pdto.getName(), pdto.getPrice());
    productService.Save(model);
    if (model == null) {
        return ResponseEntity.notFound().build();
    }
    ProductDTO dto = new ProductDTO(model.getCode(), model.getName(), model.getPrice());
    return ResponseEntity.ok(dto);
}


	
	
	
}
		

